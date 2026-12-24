import 'action.dart';
import 'context.dart';

/// Side-effect handler. Return a non-null, non-false value to intercept the
/// Action so it never reaches the Reducer. Return null to let it continue.
typedef Effect<T> = Object? Function(Action action, Context<T> ctx);

/// Combine a map of action-type → Effect. A matched handler always intercepts.
Effect<T> combineEffects<T>(Map<Object, Effect<T>> handlers) {
  return (Action action, Context<T> ctx) {
    final Effect<T>? handler = handlers[action.type];
    if (handler == null) {
      return null;
    }
    final Object? result = handler(action, ctx);
    return result ?? true;
  };
}
