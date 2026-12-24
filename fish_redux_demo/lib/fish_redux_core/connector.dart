import 'action.dart';
import 'cloneable.dart';
import 'reducer.dart';

/// SubReducer updates a slice of parent state. [isStateCopied] lets nested
/// connectors clone the parent at most once per Action.
typedef SubReducer<T> = T Function(T state, Action action, bool isStateCopied);

/// Connector slices parent state [S] down to child state [P], then writes the
/// child's new state back into the parent.
///
/// Mutable Cloneable state uses:
/// - get: S → P
/// - set: (S, P) → void
/// - clone on S
abstract class Connector<S, P> {
  P get(S state);

  void set(S state, P subState);

  SubReducer<S> subReducer(Reducer<P>? reducer) {
    return (S state, Action action, bool isStateCopied) {
      if (reducer == null) {
        return state;
      }
      final P subState = get(state);
      final P nextSubState = reducer(subState, action);
      if (identical(subState, nextSubState)) {
        return state;
      }
      final S nextState = _copyIfNeeded(state, isStateCopied);
      set(nextState, nextSubState);
      return nextState;
    };
  }
}

S _copyIfNeeded<S>(S state, bool isStateCopied) {
  if (isStateCopied) {
    return state;
  }
  if (state is Cloneable<S>) {
    return (state as Cloneable<S>).clone();
  }
  throw StateError(
    'Connector.set needs a cloned parent. Implement Cloneable<$S> on the page state.',
  );
}

/// Convenience Connector built from get / set closures.
class ConnOp<S, P> extends Connector<S, P> {
  ConnOp({
    required this._getter,
    required this._setter,
  });

  final P Function(S state) _getter;
  final void Function(S state, P subState) _setter;

  @override
  P get(S state) => _getter(state);

  @override
  void set(S state, P subState) => _setter(state, subState);
}
