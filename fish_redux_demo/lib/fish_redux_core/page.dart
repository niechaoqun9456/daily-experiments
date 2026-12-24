import 'package:flutter/widgets.dart' hide Action;

import 'action.dart';
import 'cloneable.dart';
import 'component.dart';
import 'connector.dart';
import 'context.dart';
import 'dependencies.dart';
import 'lifecycle.dart';
import 'reducer.dart';
import 'store.dart';
import 'trace.dart';

/// A Page is a Component with its own root State, created by [initState].
class Page<T extends Cloneable<T>, P> extends Component<T> {
  Page({
    required this.initState,
    required super.view,
    super.reducer,
    super.effect,
    super.dependencies,
  });

  final T Function(P? params) initState;

  Widget buildPage([P? params]) => _PageHost<T, P>(page: this, params: params);
}

class _PageHost<T extends Cloneable<T>, P> extends StatefulWidget {
  const _PageHost({required this.page, required this.params});

  final Page<T, P> page;
  final P? params;

  @override
  State<_PageHost<T, P>> createState() => _PageHostState<T, P>();
}

class _PageHostState<T extends Cloneable<T>, P> extends State<_PageHost<T, P>> {
  late final Store<T> _store;
  late final _PageContext<T> _pageContext;
  void Function()? _unsubscribe;

  @override
  void initState() {
    super.initState();
    final T initial = widget.page.initState(widget.params);
    _store = Store<T>(
      preloadedState: initial,
      reducer: _buildRootReducer(),
    );
    _pageContext = _PageContext<T>(
      host: this,
      store: _store,
      getter: _store.getState,
      owner: widget.page,
    );
    _unsubscribe = _store.subscribe(() {
      if (mounted) {
        setState(() {});
      }
    });
    WidgetsBinding.instance.addPostFrameCallback((_) {
      if (!mounted) {
        return;
      }
      _store.trace.add('Lifecycle.initState');
      _store.notifyTrace();
      _pageContext.dispatch(const Action(Lifecycle.initState));
    });
  }

  Reducer<T> _buildRootReducer() {
    final Reducer<T> pageReducer = widget.page.reducer ?? (T state, Action action) => state;
    final Map<String, Dependent<T>> slots =
        widget.page.dependencies?.slots ?? <String, Dependent<T>>{};

    return (T state, Action action) {
      T next = pageReducer(state, action);
      bool copied = !identical(next, state);
      if (copied) {
        _store.trace.add('Reducer → State (${action.type})');
      }
      for (final MapEntry<String, Dependent<T>> entry in slots.entries) {
        final Dependent<T> slot = entry.value;
        final SubReducer<T> subReducer = slot.connector.subReducer(slot.reducer);
        final T afterSlot = subReducer(next, action, copied);
        if (!identical(afterSlot, next)) {
          _store.trace.add(
            'Child Component → Connector.set → State (${entry.key}/${action.type})',
          );
          next = afterSlot;
          copied = true;
        }
      }
      return next;
    };
  }

  @override
  void dispose() {
    // Unsubscribe first: Store notifications during dispose must not call setState.
    _unsubscribe?.call();
    _unsubscribe = null;
    widget.page.effect?.call(const Action(Lifecycle.dispose), _pageContext);
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return widget.page.view(_store.state, _pageContext.dispatch, _pageContext);
  }
}

class _PageContext<T> implements Context<T> {
  _PageContext({
    required this.host,
    required this.store,
    required this.getter,
    required this.owner,
  });

  final State host;
  final Store<T> store;
  final Get<T> getter;
  final Component<T> owner;

  @override
  T get state => getter();

  @override
  BuildContext get context => host.context;

  @override
  DispatchTrace get trace => store.trace;

  @override
  Object? dispatch(Action action) {
    store.trace.add('View → dispatch(${action.type})');
    store.notifyTrace();

    if (owner.effect != null) {
      final Object? effectResult = owner.effect!.call(action, this);
      if (effectResult != null && effectResult != false) {
        store.trace.add('Effect intercepted ${action.type}; Reducer skipped');
        store.notifyTrace();
        return effectResult;
      }
    }

    store.trace.add('no Effect → Reducer (${action.type})');
    return store.dispatch(action);
  }

  @override
  Widget buildComponent(String name) {
    final Dependent<T>? slot = owner.dependencies?.slots[name];
    if (slot == null) {
      throw ArgumentError('No slot named "$name" in Dependencies.slots');
    }
    return _SlotHost<T>(
      name: name,
      parent: this,
      dependent: slot,
    );
  }
}

class _SlotHost<S> extends StatelessWidget {
  const _SlotHost({
    required this.name,
    required this.parent,
    required this.dependent,
  });

  final String name;
  final _PageContext<S> parent;
  final Dependent<S> dependent;

  @override
  Widget build(BuildContext context) {
    final dynamic subState = dependent.connector.get(parent.state);
    final _ChildContext<S> childContext = _ChildContext<S>(
      parent: parent,
      name: name,
      dependent: dependent,
      getter: () => dependent.connector.get(parent.state),
    );
    return dependent.buildView(subState, childContext.dispatch, childContext);
  }
}

class _ChildContext<S> implements Context<dynamic> {
  _ChildContext({
    required this.parent,
    required this.name,
    required this.dependent,
    required this.getter,
  });

  final _PageContext<S> parent;
  final String name;
  final Dependent<S> dependent;
  final dynamic Function() getter;

  @override
  dynamic get state => getter();

  @override
  BuildContext get context => parent.context;

  @override
  DispatchTrace get trace => parent.trace;

  @override
  Object? dispatch(Action action) {
    parent.store.trace.add('Child Component($name) → dispatch(${action.type})');
    parent.store.notifyTrace();

    final Object? effectResult = dependent.effect?.call(action, this);
    if (effectResult != null && effectResult != false) {
      parent.store.trace.add('Child Effect intercepted ${action.type}');
      parent.store.notifyTrace();
      return effectResult;
    }

    parent.store.trace.add('Child → Connector.get → Reducer → Connector.set (${action.type})');
    return parent.store.dispatch(action);
  }

  @override
  Widget buildComponent(String name) {
    throw UnsupportedError('Nested slots are omitted from this minimal core.');
  }
}
