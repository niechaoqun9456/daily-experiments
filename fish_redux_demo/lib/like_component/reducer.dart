import '../fish_redux_core/fish_redux_core.dart';
import 'action.dart';
import 'state.dart';

Reducer<LikeState> buildLikeReducer() {
  return asReducer<LikeState>(<Object, Reducer<LikeState>>{
    LikeAction.like: _like,
  });
}

LikeState _like(LikeState state, Action action) {
  return state.clone()..likes = state.likes + 1;
}
