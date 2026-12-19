# Android Hello World

Minimal native Android (Kotlin) app that shows **Hello, World!** in the center of the screen.

## Build

```bash
source /usr/local/bin/flutter-android-env   # sets ANDROID_HOME, adb, etc.
cd android_hello
./gradlew assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

## Emulator (Cloud Agent)

```bash
bash .cursor/start-android-emulator.sh android_api34
adb install -r android_hello/app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.example.helloworld/.MainActivity
```

Use **API 34** (`android_api34`) on headless cloud VMs; API 37 images are less stable here. The start script waits for PackageManager and disables the emulator crash-consent dialog (`-crash-report-mode disabled`).