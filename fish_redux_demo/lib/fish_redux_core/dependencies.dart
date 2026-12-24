import 'package:flutter/widgets.dart' hide Action;

import 'action.dart';
import 'component.dart';
import 'connector.dart';
import 'context.dart';
import 'effect.dart';
import 'reducer.dart';

/// A child Component bound to a parent through a Connector.
///
/// The child type is erased at the slot boundary. View / reducer / effect stay
/// wrapped so they are always invoked with the real child state type.
class Dependent<S> {
  Dependent({
    required this.connector,
    required this.reducer,
    required this.effect,
    required this.buildView,
  });

  final Connector<S, dynamic> connector;
  final Reducer<dynamic>? reducer;
  final Effect<dynamic>? effect;
  final Widget Function(
    dynamic subState,
    Dispatch dispatch,
    ViewService viewService,
  ) buildView;
}

/// Parent → child wiring. Fish Redux Pages declare slots here, then the View
/// mounts them with `viewService.buildComponent('slotName')`.
class Dependencies<S> {
  Dependencies({Map<String, Dependent<S>>? slots})
      : slots = slots ?? <String, Dependent<S>>{};

  final Map<String, Dependent<S>> slots;
}

/// Bind a child Component to a parent Connector. Dart operators cannot declare
/// type parameters, so this helper stands in for Fish Redux's `component + connector`.
Dependent<S> slotOf<S, P>(Component<P> component, Connector<S, P> connector) {
  return Dependent<S>(
    connector: _ErasedConnector<S, P>(connector),
    reducer: component.reducer == null
        ? null
        : (dynamic state, Action action) => component.reducer!(state as P, action),
    effect: component.effect == null
        ? null
        : (Action action, Context<dynamic> ctx) =>
            component.effect!(action, ctx as Context<P>),
    buildView: (dynamic subState, Dispatch dispatch, ViewService viewService) {
      return component.view(subState as P, dispatch, viewService);
    },
  );
}

class _ErasedConnector<S, P> extends Connector<S, dynamic> {
  _ErasedConnector(this._inner);

  final Connector<S, P> _inner;

  @override
  dynamic get(S state) => _inner.get(state);

  @override
  void set(S state, dynamic subState) => _inner.set(state, subState as P);
}
