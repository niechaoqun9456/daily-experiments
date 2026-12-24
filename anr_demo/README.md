# ANR Demo

Minimal native Android (Kotlin) app for interview discussion of ANR diagnosis.

## What it shows

- A main-thread heartbeat that increments every 200ms. If the counter freezes, the UI thread is stuck.
- **Trigger Main Thread Block ANR**: `Thread.sleep(22_000)` on the UI thread. Further taps produce a real `Input dispatching timed out` ANR. The API 37 emulator used here reports a 15s input dispatch timeout, so the block is longer than the classic 5s phone timeout.
- **Trigger Deadlock ANR**: AB-BA deadlock between the main thread (`lockA` then `lockB`) and `AnrDeadlockWorker` (`lockB` then `lockA`). Traces show `BLOCKED (on object monitor)` and `held by thread`.

## Build

```bash
cd anr_demo
./gradlew :app:assembleDebug :app:testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb shell am start -n com.example.anrdemo/.MainActivity
```
