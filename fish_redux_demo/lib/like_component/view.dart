import 'package:material_ui/material_ui.dart';

import '../fish_redux_core/fish_redux_core.dart';
import 'action.dart';
import 'state.dart';

Widget buildLikeView(
  LikeState state,
  Dispatch dispatch,
  ViewService viewService,
) {
  return Card(
    child: Padding(
      padding: const EdgeInsets.all(16),
      child: Row(
        children: <Widget>[
          Expanded(
            child: Column(
              crossAxisAlignment: CrossAxisAlignment.start,
              children: <Widget>[
                Text(
                  'Child Component · Connector',
                  style: Theme.of(viewService.context).textTheme.titleMedium,
                ),
                const SizedBox(height: 4),
                Text(
                  'likes: ${state.likes}',
                  key: const Key('childLikes'),
                ),
              ],
            ),
          ),
          FilledButton(
            key: const Key('childLikeButton'),
            onPressed: () => dispatch(LikeActionCreator.like()),
            child: const Text('Like'),
          ),
        ],
      ),
    ),
  );
}
