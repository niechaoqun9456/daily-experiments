import '../fish_redux_core/fish_redux_core.dart';

class LikeState implements Cloneable<LikeState> {
  LikeState({required this.likes});

  int likes;

  @override
  LikeState clone() => LikeState(likes: likes);
}
