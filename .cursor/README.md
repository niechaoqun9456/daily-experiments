# Flutter + Android Cloud Agent environment

Pinned stable toolchain (Dec 2026):

- Flutter **3.50.3** (stable)
- Android SDK **API 37.2** (`platforms;android-37.2`)
- Build-tools **37.0.0**
- Emulator system image: **Google Play x86_64** on API 37.2
- Default AVD: `flutter_api37_playstore`

## Every new agent session

```bash
source /usr/local/bin/flutter-android-env
flutter doctor -v
```

## Start the Android emulator (requires nested virtualization / KVM)

```bash
bash .cursor/start-android-emulator.sh
# or: tmux attach -t android-emulator
```

After boot:

```bash
adb devices -l
flutter devices
```

## Notes

- Nested virtualization (`virtualization: "nested"` in `environment.json`) is required for a usable emulator.
- Verify KVM on a fresh agent booted from the environment build: `[ -r /dev/kvm ] && [ -w /dev/kvm ]` and `emulator -accel-check`.
- `start-android-emulator.sh` repairs AVD `target=android-0` left by cmdline-tools 19 on API 37.2, enables `GLDirectMem`, and waits until SurfaceFlinger stays up. `boot_completed=1` alone is not enough on this image.