import 'package:fish_redux_demo/counter_page/action.dart';
import 'package:fish_redux_demo/counter_page/effect.dart';
import 'package:fish_redux_demo/counter_page/reducer.dart';
import 'package:fish_redux_demo/counter_page/state.dart';
import 'package:fish_redux_demo/fish_redux_core/fish_redux_core.dart';
import 'package:flutter/widgets.dart' hide Action;
import 'package:flutter_test/flutter_test.dart';

void main() {
  test('Effect intercepts incrementAsync and later dispatches Reducer actions', () async {
    final _Harness harness = _Harness();
    final Effect<CounterState> effect = buildCounterEffect();

    final Object? intercepted = effect(CounterActionCreator.incrementAsync(), harness.ctx);
    expect(intercepted, isNotNull);
    expect(intercepted, isNot(false));
    expect(harness.state.count, 0);
    expect(harness.state.busy, isTrue);
    expect(harness.state.status, 'effect: waiting 1500ms');

    await Future<void>.delayed(const Duration(milliseconds: 1700));

    expect(harness.state.count, 1);
    expect(harness.state.busy, isFalse);
    expect(harness.state.status, 'ready');
    expect(
      harness.dispatched.map((Action action) => action.type),
      containsAll(<Object>[
        CounterAction.setBusy,
        CounterAction.setStatus,
        CounterAction.increment,
      ]),
    );
  });

  test('Effect returns null for Reducer actions so they are not intercepted', () {
    final _Harness harness = _Harness();
    final Effect<CounterState> effect = buildCounterEffect();

    expect(effect(CounterActionCreator.increment(), harness.ctx), isNull);
    expect(harness.state.count, 0);
  });

  test('initState lifecycle Effect marks the page ready', () {
    final _Harness harness = _Harness();
    final Effect<CounterState> effect = buildCounterEffect();

    final Object? intercepted = effect(const Action(Lifecycle.initState), harness.ctx);
    expect(intercepted, isNotNull);
    expect(harness.state.status, 'ready');
  });
}

class _Harness {
  _Harness() {
    state = initCounterState(null);
    ctx = _TestContext(this);
  }

  late CounterState state;
  late final _TestContext ctx;
  final List<Action> dispatched = <Action>[];
  final Reducer<CounterState> reducer = buildCounterReducer();
}

class _TestContext implements Context<CounterState> {
  _TestContext(this.harness);

  final _Harness harness;

  @override
  CounterState get state => harness.state;

  @override
  BuildContext get context => throw UnsupportedError('no widget tree in this unit test');

  @override
  DispatchTrace get trace => DispatchTrace();

  @override
  Object? dispatch(Action action) {
    harness.dispatched.add(action);
    harness.state = harness.reducer(harness.state, action);
    return null;
  }

  @override
  Widget buildComponent(String name) {
    throw UnsupportedError('no slots in this unit test');
  }
}
