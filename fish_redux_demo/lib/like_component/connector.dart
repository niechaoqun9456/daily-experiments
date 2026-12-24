import '../counter_page/state.dart';
import '../fish_redux_core/fish_redux_core.dart';
import 'state.dart';

/// Slices [CounterState.like] out of the Page, then writes the child's new
/// [LikeState] back into a cloned Page state.
class LikeConnector extends Connector<CounterState, LikeState> {
  @override
  LikeState get(CounterState state) => state.like;

  @override
  void set(CounterState state, LikeState subState) {
    state.like = subState;
  }
}
