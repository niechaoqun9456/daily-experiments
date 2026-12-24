import '../fish_redux_core/fish_redux_core.dart';
import '../like_component/component.dart';
import '../like_component/connector.dart';
import 'effect.dart';
import 'reducer.dart';
import 'state.dart';
import 'view.dart';

class CounterPage extends Page<CounterState, Object> {
  CounterPage()
      : super(
          initState: initCounterState,
          view: buildCounterView,
          reducer: buildCounterReducer(),
          effect: buildCounterEffect(),
          dependencies: Dependencies<CounterState>(
            slots: <String, Dependent<CounterState>>{
              'like': slotOf(LikeComponent(), LikeConnector()),
            },
          ),
        );
}
