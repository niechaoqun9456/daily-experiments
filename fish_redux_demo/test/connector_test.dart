import 'package:fish_redux_demo/counter_page/state.dart';
import 'package:fish_redux_demo/like_component/action.dart';
import 'package:fish_redux_demo/like_component/connector.dart';
import 'package:fish_redux_demo/like_component/reducer.dart';
import 'package:fish_redux_demo/like_component/state.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  test('Connector.get slices LikeState out of CounterState', () {
    final CounterState page = initCounterState(null)..like.likes = 4;
    final LikeConnector connector = LikeConnector();

    final LikeState slice = connector.get(page);

    expect(slice.likes, 4);
    expect(identical(slice, page.like), isTrue);
  });

  test('Connector.set writes child state back into the Page state', () {
    final CounterState page = initCounterState(null);
    final LikeConnector connector = LikeConnector();

    connector.set(page, LikeState(likes: 7));

    expect(page.like.likes, 7);
  });

  test('Connector.subReducer clones Page state and merges the child Reducer result', () {
    final CounterState original = initCounterState(null);
    final LikeConnector connector = LikeConnector();
    final subReducer = connector.subReducer(buildLikeReducer());

    final CounterState next = subReducer(original, LikeActionCreator.like(), false);

    expect(original.like.likes, 0);
    expect(next.like.likes, 1);
    expect(identical(original, next), isFalse);
  });
}
