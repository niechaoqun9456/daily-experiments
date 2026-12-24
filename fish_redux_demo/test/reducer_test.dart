import 'package:fish_redux_demo/counter_page/action.dart';
import 'package:fish_redux_demo/counter_page/reducer.dart';
import 'package:fish_redux_demo/counter_page/state.dart';
import 'package:fish_redux_demo/fish_redux_core/fish_redux_core.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  test('Reducer is pure: increment clones state and leaves the original unchanged', () {
    final CounterState original = initCounterState(null)..status = 'ready';
    final Reducer<CounterState> reducer = buildCounterReducer();

    final CounterState next = reducer(original, CounterActionCreator.increment());

    expect(original.count, 0);
    expect(next.count, 1);
    expect(identical(original, next), isFalse);
    expect(identical(original.like, next.like), isFalse);
  });

  test('Reducer ignores Effect-only actions and returns the same instance', () {
    final CounterState original = initCounterState(null);
    final Reducer<CounterState> reducer = buildCounterReducer();

    final CounterState next = reducer(original, CounterActionCreator.incrementAsync());

    expect(identical(original, next), isTrue);
    expect(next.count, 0);
  });
}
