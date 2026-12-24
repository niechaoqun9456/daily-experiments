import 'package:material_ui/material_ui.dart';

import '../fish_redux_core/fish_redux_core.dart';
import 'action.dart';
import 'state.dart';

Widget buildCounterView(
  CounterState state,
  Dispatch dispatch,
  ViewService viewService,
) {
  return Scaffold(
    appBar: AppBar(
      title: const Text('Fish Redux Demo'),
    ),
    body: SafeArea(
      child: Padding(
        padding: const EdgeInsets.fromLTRB(16, 12, 16, 12),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.stretch,
          children: <Widget>[
            _ParentCard(state: state, dispatch: dispatch),
            const SizedBox(height: 12),
            viewService.buildComponent('like'),
            const SizedBox(height: 12),
            Expanded(child: _TraceCard(lines: viewService.trace.lines)),
          ],
        ),
      ),
    ),
  );
}

class _ParentCard extends StatelessWidget {
  const _ParentCard({required this.state, required this.dispatch});

  final CounterState state;
  final Dispatch dispatch;

  @override
  Widget build(BuildContext context) {
    final ColorScheme colors = Theme.of(context).colorScheme;
    return Card(
      child: Padding(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: <Widget>[
            Text('Page · root State', style: Theme.of(context).textTheme.titleMedium),
            const SizedBox(height: 8),
            Text(
              '${state.count}',
              key: const Key('parentCount'),
              style: Theme.of(context).textTheme.displaySmall,
            ),
            Text(
              'status: ${state.status}',
              key: const Key('parentStatus'),
              style: TextStyle(color: colors.primary),
            ),
            const SizedBox(height: 12),
            Wrap(
              spacing: 8,
              runSpacing: 8,
              children: <Widget>[
                FilledButton(
                  key: const Key('syncIncrementButton'),
                  onPressed: () => dispatch(CounterActionCreator.increment()),
                  child: const Text('Sync +1  (Reducer)'),
                ),
                FilledButton.tonal(
                  key: const Key('asyncIncrementButton'),
                  onPressed: state.busy
                      ? null
                      : () => dispatch(CounterActionCreator.incrementAsync()),
                  child: const Text('Async +1  (Effect)'),
                ),
              ],
            ),
          ],
        ),
      ),
    );
  }
}

class _TraceCard extends StatelessWidget {
  const _TraceCard({required this.lines});

  final List<String> lines;

  @override
  Widget build(BuildContext context) {
    return Card(
      color: Theme.of(context).colorScheme.surfaceContainerHighest,
      child: Padding(
        padding: const EdgeInsets.all(12),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: <Widget>[
            Text('Dispatch trace', style: Theme.of(context).textTheme.titleSmall),
            const SizedBox(height: 8),
            Expanded(
              child: SingleChildScrollView(
                key: const Key('dispatchTrace'),
                reverse: true,
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: <Widget>[
                    for (final String line in lines)
                      Text(
                        line,
                        style: Theme.of(context).textTheme.bodySmall?.copyWith(
                              fontFamily: 'monospace',
                              height: 1.35,
                            ),
                      ),
                  ],
                ),
              ),
            ),
          ],
        ),
      ),
    );
  }
}
