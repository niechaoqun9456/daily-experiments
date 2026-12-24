import '../fish_redux_core/fish_redux_core.dart';
import '../like_component/state.dart';

/// Root Page state. The child Component never owns this object; it only sees
/// the slice produced by [LikeConnector.get].
class CounterState implements Cloneable<CounterState> {
  CounterState({
    required this.count,
    required this.status,
    required this.busy,
    required this.like,
  });

  int count;
  String status;
  bool busy;
  LikeState like;

  @override
  CounterState clone() {
    return CounterState(
      count: count,
      status: status,
      busy: busy,
      like: like.clone(),
    );
  }
}

CounterState initCounterState(Object? _) {
  return CounterState(
    count: 0,
    status: 'booting',
    busy: false,
    like: LikeState(likes: 0),
  );
}
