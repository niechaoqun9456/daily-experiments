import 'action.dart';
import 'reducer.dart';
import 'trace.dart';

typedef Subscribe = void Function() Function(void Function() callback);

/// Minimal Redux store: holds state, runs the Reducer, notifies listeners.
class Store<T> {
  Store({
    required T preloadedState,
    required this._reducer,
    DispatchTrace? trace,
  })  : _state = preloadedState,
        trace = trace ?? DispatchTrace();

  T _state;
  final Reducer<T> _reducer;
  final DispatchTrace trace;
  final List<void Function()> _listeners = <void Function()>[];

  T get state => _state;

  T getState() => _state;

  Object? dispatch(Action action) {
    final T next = _reducer(_state, action);
    if (!identical(next, _state)) {
      _state = next;
      _notify();
    } else {
      // Trace lines can change even when state does not (Effect intercept).
      _notify();
    }
    return null;
  }

  /// Force a rebuild after a trace-only update (Effect started, no Reducer yet).
  void notifyTrace() => _notify();

  void Function() subscribe(void Function() callback) {
    _listeners.add(callback);
    return () => _listeners.remove(callback);
  }

  void _notify() {
    for (final void Function() listener in List<void Function()>.of(_listeners)) {
      listener();
    }
  }
}
