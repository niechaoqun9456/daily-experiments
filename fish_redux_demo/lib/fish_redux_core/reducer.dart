import 'action.dart';

/// Pure synchronous state transition. If the Reducer does not handle [action],
/// it must return the same [state] instance.
typedef Reducer<T> = T Function(T state, Action action);

/// Combine a map of action-type → handler into one Reducer.
Reducer<T> asReducer<T>(Map<Object, Reducer<T>> handlers) {
  return (T state, Action action) {
    final Reducer<T>? handler = handlers[action.type];
    if (handler == null) {
      return state;
    }
    return handler(state, action);
  };
}
