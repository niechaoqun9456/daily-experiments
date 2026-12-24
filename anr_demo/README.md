# ANR Demo

Minimal Kotlin app that freezes the main thread so you can capture a real
**Input dispatching timed out** ANR.

The clock is posted on the main looper. When you tap **Trigger ANR**, the click
handler calls `Thread.sleep(25_000)` on the UI thread. The clock stops. A second
tap or key event then sits in the input queue until Android shows
**App isn't responding**.

On a typical phone the input timeout is 5s. This repo's Cloud emulator sets
`ro.hw_timeout_multiplier=3`, so `dispatchingTimeout` is 15s. The 25s sleep
leaves enough margin for the system ANR dialog to appear.

## Run

```bash
./gradlew :app:installDebug
adb shell am start -n com.example.anrdemo/.MainActivity
```

## Trigger a real ANR

1. Launch the app and confirm the clock is ticking.
2. Tap **Trigger ANR (block 25s)**.
3. Immediately send another input event (tap **Second tap target**, or
   `adb shell input tap` / `adb shell input keyevent`).
4. Wait for the system ANR dialog: about 5 seconds on a phone, about 15 seconds
   on this emulator.

Input ANRs need a pending input event. Sleeping on the main thread alone is
often not enough; the extra tap is what makes InputDispatcher raise the dialog.

## Collect logs

```bash
adb logcat -d | grep -E 'ANR in|Input dispatching|ActivityManager'
adb root
adb shell ls /data/anr
adb pull /data/anr ./anr-traces
```
