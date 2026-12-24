# Fish Redux Demo

Minimal Flutter demo of Fish Redux roles: Page, State, Action, View, Effect, Reducer, child Component, Connector, and Dependencies slots.

## Why a local core?

This environment runs **Flutter 3.50.3 / Dart 3.14.3**. Upstream [`fish_redux: ^0.3.8`](https://pub.dev/packages/fish_redux) is pre-null-safety and does not compile on Dart 3. The demo therefore ships a small, readable Dart 3 reimplementation in `lib/fish_redux_core/` instead of fighting the legacy pub constraint.

## Layout

```
lib/
├── fish_redux_core/     # Action, Context, Effect, Reducer, Connector, Component, Page, Store
├── counter_page/        # Page + root State + Effect + Reducer + View
├── like_component/      # Child Component + Connector.get/set
└── main.dart
```

Dispatch paths shown in the on-screen trace:

- Sync: `View → Reducer → State`
- Async: `View → Effect → (delay) → Reducer → State`
- Child: `Child Component → Connector.set → State`

## Run

```bash
source /usr/local/bin/flutter-android-env
cd fish_redux_demo
flutter test
flutter build apk --debug
adb install -r build/app/outputs/flutter-apk/app-debug.apk
adb shell am start -n com.example.fish_redux_demo/.MainActivity
```
