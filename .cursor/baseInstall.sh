#!/usr/bin/env bash
set -euo pipefail

# Pinned toolchain versions (stable / latest non-preview as of Dec 2026).
CMDLINE_TOOLS_BUILD=13114758
FLUTTER_VERSION=3.50.3
ANDROID_PLATFORM='platforms;android-37.2'
ANDROID_BUILD_TOOLS='build-tools;37.0.0'
ANDROID_SYSTEM_IMAGE='system-images;android-37.2;google_apis_playstore;x86_64'
ANDROID_AVD_NAME='flutter_api37_playstore'
ANDROID_HOME=/opt/android-sdk
FLUTTER_ROOT=/opt/flutter

sudo apt-get update
sudo DEBIAN_FRONTEND=noninteractive apt-get install -y --no-install-recommends \
  curl unzip xz-utils git ca-certificates \
  libc6-dev-i386 lib32z1 lib32stdc++6

sudo mkdir -p "${ANDROID_HOME}/cmdline-tools"
if [[ ! -x "${ANDROID_HOME}/cmdline-tools/latest/bin/sdkmanager" ]]; then
  tmp_dir="$(mktemp -d)"
  curl -fsSL -o "${tmp_dir}/cmdline-tools.zip" \
    "https://dl.google.com/android/repository/commandlinetools-linux-${CMDLINE_TOOLS_BUILD}_latest.zip"
  unzip -q "${tmp_dir}/cmdline-tools.zip" -d "${tmp_dir}"
  sudo rm -rf "${ANDROID_HOME}/cmdline-tools/latest"
  sudo mv "${tmp_dir}/cmdline-tools" "${ANDROID_HOME}/cmdline-tools/latest"
  rm -rf "${tmp_dir}"
fi

sudo chown -R ubuntu:ubuntu "${ANDROID_HOME}"

sudo ln -sf "${ANDROID_HOME}/cmdline-tools/latest/bin/sdkmanager" /usr/local/bin/sdkmanager
sudo ln -sf "${ANDROID_HOME}/cmdline-tools/latest/bin/avdmanager" /usr/local/bin/avdmanager

export ANDROID_HOME
export ANDROID_SDK_ROOT="${ANDROID_HOME}"
export PATH="${PATH}:${ANDROID_HOME}/cmdline-tools/latest/bin"

set +o pipefail
yes | sdkmanager --sdk_root="${ANDROID_HOME}" --licenses
set -o pipefail

sdkmanager --sdk_root="${ANDROID_HOME}" \
  "platform-tools" \
  "emulator" \
  "${ANDROID_PLATFORM}" \
  "${ANDROID_BUILD_TOOLS}" \
  "${ANDROID_SYSTEM_IMAGE}"

sudo ln -sf "${ANDROID_HOME}/platform-tools/adb" /usr/local/bin/adb
sudo ln -sf "${ANDROID_HOME}/emulator/emulator" /usr/local/bin/emulator

if ! avdmanager list avd | grep -q "Name: ${ANDROID_AVD_NAME}"; then
  echo no | avdmanager create avd \
    --name "${ANDROID_AVD_NAME}" \
    --package "${ANDROID_SYSTEM_IMAGE}" \
    --device "pixel_7" \
    --force
fi

# cmdline-tools 19 writes target=android-0 for android-37.2. Repair it so the
# emulator enables GLDirectMem and SurfaceFlinger can stay up.
AVD_INI="${HOME}/.android/avd/${ANDROID_AVD_NAME}.ini"
AVD_TARGET="$(printf '%s\n' "${ANDROID_SYSTEM_IMAGE}" | cut -d';' -f2)"
if [[ -f "${AVD_INI}" && -n "${AVD_TARGET}" ]]; then
  if grep -q '^target=' "${AVD_INI}"; then
    sed -i "s/^target=.*/target=${AVD_TARGET}/" "${AVD_INI}"
  else
    printf 'target=%s\n' "${AVD_TARGET}" >> "${AVD_INI}"
  fi
fi

if [[ ! -x "${FLUTTER_ROOT}/bin/flutter" ]]; then
  tmp_flutter="$(mktemp)"
  curl -fsSL -o "${tmp_flutter}" \
    "https://storage.googleapis.com/flutter_infra_release/releases/stable/linux/flutter_linux_${FLUTTER_VERSION}-stable.tar.xz"
  sudo mkdir -p /opt
  sudo tar -xJf "${tmp_flutter}" -C /opt
  rm -f "${tmp_flutter}"
fi
sudo ln -sf "${FLUTTER_ROOT}/bin/flutter" /usr/local/bin/flutter
sudo ln -sf "${FLUTTER_ROOT}/bin/dart" /usr/local/bin/dart

sudo tee /usr/local/bin/flutter-android-env >/dev/null <<EOF
: "\${ANDROID_HOME:=${ANDROID_HOME}}"
export ANDROID_SDK_ROOT="\${ANDROID_SDK_ROOT:-\${ANDROID_HOME}}"
: "\${FLUTTER_ROOT:=${FLUTTER_ROOT}}"
export PATH="/usr/local/bin:\${FLUTTER_ROOT}/bin:\${ANDROID_HOME}/cmdline-tools/latest/bin:\${ANDROID_HOME}/platform-tools:\${ANDROID_HOME}/emulator:\${PATH}"
export ANDROID_AVD_NAME="${ANDROID_AVD_NAME}"
EOF
sudo chmod 0755 /usr/local/bin/flutter-android-env

# shellcheck disable=SC1091
source /usr/local/bin/flutter-android-env
flutter --version
flutter precache --android
flutter doctor -v