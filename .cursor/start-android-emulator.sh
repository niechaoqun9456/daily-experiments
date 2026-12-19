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

SESSION_NAME="android-emulator"
tmux -f /exec-daemon/tmux.portal.conf has-session -t "=${SESSION_NAME}" 2>/dev/null && \
  tmux -f /exec-daemon/tmux.portal.conf kill-session -t "${SESSION_NAME}" || true

tmux -f /exec-daemon/tmux.portal.conf new-session -d -s "${SESSION_NAME}" -e DISPLAY="${DISPLAY:-:1}" -- \
  emulator -avd "${AVD_NAME}" \
    -no-audio \
    -no-boot-anim \
    -gpu swiftshader_indirect \
    -memory 4096 \
    -no-snapshot \
    -crash-report-mode disabled \
    2>&1 | tee "/tmp/${SESSION_NAME}.log"

echo "Started emulator in tmux session: ${SESSION_NAME} (log: /tmp/${SESSION_NAME}.log)"

wait_for_pm() {
  for _ in $(seq 1 90); do
  if adb wait-for-device 2>/dev/null \
    && adb shell getprop sys.boot_completed 2>/dev/null | grep -q 1 \
    && adb shell pm path android 2>/dev/null | grep -q package \
    && adb shell cmd package list packages 2>/dev/null | head -1 | grep -q package; then
      sleep 8
      return 0
    fi
    sleep 2
  done
  return 1
}

if wait_for_pm; then
  echo "Emulator boot completed (PackageManager ready)."
  adb devices -l
  exit 0
fi

echo "Timed out waiting for emulator boot; check /tmp/${SESSION_NAME}.log" >&2
exit 1