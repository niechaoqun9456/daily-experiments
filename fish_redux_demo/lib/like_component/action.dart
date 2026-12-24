import '../fish_redux_core/fish_redux_core.dart';

enum LikeAction { like }

class LikeActionCreator {
  static Action like() => const Action(LikeAction.like);
}
