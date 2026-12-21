#!/usr/bin/env bash
set -euo pipefail

# shellcheck disable=SC1091
source /usr/local/bin/flutter-android-env

AVD_NAME="${1:-${ANDROID_AVD_NAME}}"

if ! avdmanager list avd | grep -q "Name: ${AVD_NAME}"; then
  echo "AVD not found: ${AVD_NAME}" >&2
  avdmanager list avd >&2
  exit 1
fi

if pgrep -f "emulator.*-avd ${AVD_NAME}" >/dev/null 2>&1; then
  echo "Emulator already running for AVD: ${AVD_NAME}"
  exit 0
fi

if [[ ! -r /dev/kvm || ! -w /dev/kvm ]]; then
  echo "Warning: /dev/kvm is not readable/writable; emulator will be slow or fail." >&2
  ls -l /dev/kvm >&2 || true
fi

# cmdline-tools 19 writes target=android-0 for dotted images such as android-37.2.
# The emulator then skips GLDirectMem, and SurfaceFlinger abort-loops on
# hasReadColorBufferDma even after sys.boot_completed=1.
fix_avd_target() {
  local avd_ini="${HOME}/.android/avd/${AVD_NAME}.ini"
  local config_ini="${HOME}/.android/avd/${AVD_NAME}.avd/config.ini"
  local sysdir=""
  local target=""

  if [[ ! -f "${avd_ini}" || ! -f "${config_ini}" ]]; then
    echo "Warning: AVD metadata missing for ${AVD_NAME}; skip target repair." >&2
    return 0
  fi

  sysdir="$(grep -E '^image.sysdir.1[[:space:]]*=' "${config_ini}" | head -1 | cut -d= -f2- | tr -d '[:space:]')"
  target="$(printf '%s\n' "${sysdir}" | sed -n 's#.*system-images/\(android-[^/]*\)/.*#\1#p')"
  if [[ -z "${target}" ]]; then
    echo "Warning: could not derive AVD target from ${config_ini}" >&2
    return 0
  fi

  if grep -q '^target=' "${avd_ini}"; then
    if ! grep -q "^target=${target}$" "${avd_ini}"; then
      echo "Repairing AVD target in ${avd_ini}: $(grep '^target=' "${avd_ini}") -> target=${target}"
      sed -i "s/^target=.*/target=${target}/" "${avd_ini}"
    fi
  else
    echo "Adding missing AVD target=${target} to ${avd_ini}"
    printf 'target=%s\n' "${target}" >> "${avd_ini}"
  fi
}

fix_avd_target

SESSION_NAME="android-emulator"
tmux -f /exec-daemon/tmux.portal.conf has-session -t "=${SESSION_NAME}" 2>/dev/null && \
  tmux -f /exec-daemon/tmux.portal.conf kill-session -t "${SESSION_NAME}" || true

# 2G guest RAM leaves headroom for Gradle on this 15G cloud VM. 4G guest RAM
# previously pushed qemu RSS past the cgroup limit and got the emulator OOM-killed.
tmux -f /exec-daemon/tmux.portal.conf new-session -d -s "${SESSION_NAME}" -e DISPLAY="${DISPLAY:-:1}" -- \
  emulator -avd "${AVD_NAME}" \
    -no-audio \
    -no-boot-anim \
    -gpu swiftshader_indirect \
    -memory 2048 \
    -cores 2 \
    -no-snapshot \
    -camera-back none \
    -camera-front none \
    -feature GLDirectMem,HasSharedSlotsHostMemoryAllocator \
    -crash-report-mode disabled \
    2>&1 | tee "/tmp/${SESSION_NAME}.log"

echo "Started emulator in tmux session: ${SESSION_NAME} (log: /tmp/${SESSION_NAME}.log)"

adb_shell() {
  timeout 8 adb shell "$@"
}

wait_for_stable_boot() {
  local stable=0
  local last_sf=""
  local boot=""
  local sf=""
  local activity=""

  timeout 90 adb wait-for-device >/dev/null 2>&1 || true

  for _ in $(seq 1 90); do
    boot="$(adb_shell getprop sys.boot_completed 2>/dev/null | tr -d '\r' || true)"
    sf="$(adb_shell pidof surfaceflinger 2>/dev/null | tr -d '\r' || true)"
    activity="$(adb_shell service check activity 2>/dev/null | tr -d '\r' || true)"

    if [[ "${boot}" == "1" \
      && -n "${sf}" \
      && "${activity}" == *"found"* ]] \
      && adb_shell pm path android 2>/dev/null | grep -q package \
      && adb_shell cmd package list packages 2>/dev/null | head -1 | grep -q package; then
      if [[ -n "${last_sf}" && "${last_sf}" != "${sf}" ]]; then
        echo "SurfaceFlinger restarted (${last_sf} -> ${sf}); waiting for a stable graphics stack."
        stable=0
      else
        stable=$((stable + 1))
      fi
      last_sf="${sf}"
      if [[ "${stable}" -ge 4 ]]; then
        return 0
      fi
    else
      stable=0
    fi
    sleep 2
  done
  return 1
}

if wait_for_stable_boot; then
  echo "Emulator boot completed (PackageManager and SurfaceFlinger ready)."
  adb devices -l
  exit 0
fi

echo "Timed out waiting for emulator boot; check /tmp/${SESSION_NAME}.log" >&2
exit 1
