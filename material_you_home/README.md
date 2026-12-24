# Material You Home

Native Android Jetpack Compose (Material 3) recreation of the Figma screen **Pixel 9 Pro — Home**.

```bash
./gradlew :app:assembleDebug :app:testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.example.materialyouhome/.MainActivity
```
