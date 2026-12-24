import '../fish_redux_core/fish_redux_core.dart';

enum CounterAction {
  /// Sync path: View → Reducer → State
  increment,

  /// Async path: View → Effect → (later) Reducer → State
  incrementAsync,

  setStatus,
  setBusy,
}

class CounterActionCreator {
  static Action increment() => const Action(CounterAction.increment);

  static Action incrementAsync() => const Action(CounterAction.incrementAsync);

  static Action setStatus(String status) =>
      Action(CounterAction.setStatus, payload: status);

  static Action setBusy(bool busy) => Action(CounterAction.setBusy, payload: busy);
}
