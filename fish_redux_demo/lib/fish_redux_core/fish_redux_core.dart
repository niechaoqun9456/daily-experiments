/// Minimal Dart 3 Fish Redux core.
///
/// Upstream `fish_redux: ^0.3.8` is pre-null-safety and does not run on Dart 3.
/// This folder reimplements the roles a reader needs to inspect:
/// Action, Context, Effect, Reducer, Connector, Component, Page, Dependencies, Store.
library;

export 'action.dart';
export 'cloneable.dart';
export 'component.dart';
export 'connector.dart';
export 'context.dart';
export 'dependencies.dart';
export 'effect.dart';
export 'lifecycle.dart';
export 'page.dart';
export 'reducer.dart';
export 'store.dart';
export 'trace.dart';
