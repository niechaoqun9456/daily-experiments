import '../fish_redux_core/fish_redux_core.dart';
import 'action.dart';
import 'state.dart';

Effect<CounterState> buildCounterEffect() {
  return combineEffects<CounterState>(<Object, Effect<CounterState>>{
    Lifecycle.initState: _onInit,
    CounterAction.incrementAsync: _onIncrementAsync,
  });
}

Object? _onInit(Action action, Context<CounterState> ctx) {
  ctx.dispatch(CounterActionCreator.setStatus('ready'));
  return true;
}

Object? _onIncrementAsync(Action action, Context<CounterState> ctx) async {
  if (ctx.state.busy) {
    return true;
  }
  ctx.dispatch(CounterActionCreator.setBusy(true));
  ctx.dispatch(CounterActionCreator.setStatus('effect: waiting 1500ms'));
  await Future<void>.delayed(const Duration(milliseconds: 1500));
  ctx.dispatch(CounterActionCreator.increment());
  ctx.dispatch(CounterActionCreator.setBusy(false));
  ctx.dispatch(CounterActionCreator.setStatus('ready'));
  return true;
}
