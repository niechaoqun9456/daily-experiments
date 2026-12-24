import '../fish_redux_core/fish_redux_core.dart';
import 'action.dart';
import 'state.dart';

Reducer<CounterState> buildCounterReducer() {
  return asReducer<CounterState>(<Object, Reducer<CounterState>>{
    CounterAction.increment: _increment,
    CounterAction.setStatus: _setStatus,
    CounterAction.setBusy: _setBusy,
  });
}

CounterState _increment(CounterState state, Action action) {
  return state.clone()..count = state.count + 1;
}

CounterState _setStatus(CounterState state, Action action) {
  return state.clone()..status = action.payload! as String;
}

CounterState _setBusy(CounterState state, Action action) {
  return state.clone()..busy = action.payload! as bool;
}
