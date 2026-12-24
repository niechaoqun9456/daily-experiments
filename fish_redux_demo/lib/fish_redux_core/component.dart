import 'package:flutter/widgets.dart' hide Action;

import 'action.dart';
import 'context.dart';
import 'dependencies.dart';
import 'effect.dart';
import 'reducer.dart';

/// Pure view builder: render [state], send intents through [dispatch].
typedef ViewBuilder<T> = Widget Function(
  T state,
  Dispatch dispatch,
  ViewService viewService,
);

/// A Fish Redux Component owns a view plus optional Reducer, Effect, and slots.
class Component<T> {
  Component({
    required this.view,
    this.reducer,
    this.effect,
    this.dependencies,
  });

  final ViewBuilder<T> view;
  final Reducer<T>? reducer;
  final Effect<T>? effect;
  final Dependencies<T>? dependencies;
}
