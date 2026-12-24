import '../fish_redux_core/fish_redux_core.dart';
import 'reducer.dart';
import 'state.dart';
import 'view.dart';

class LikeComponent extends Component<LikeState> {
  LikeComponent()
      : super(
          view: buildLikeView,
          reducer: buildLikeReducer(),
        );
}
