import 'package:flutter/widgets.dart' hide Action;

import 'action.dart';
import 'trace.dart';

/// View-side helpers: build slotted children and read the dispatch trace.
abstract class ViewService {
  Widget buildComponent(String name);

  BuildContext get context;

  DispatchTrace get trace;
}

/// Effect-side context: latest state, dispatch, and the same view helpers.
abstract class Context<T> implements ViewService {
  T get state;

  Object? dispatch(Action action);
}
