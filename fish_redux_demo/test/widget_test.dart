import 'package:fish_redux_demo/main.dart';
import 'package:material_ui/material_ui.dart';
import 'package:flutter_test/flutter_test.dart';

void main() {
  testWidgets('sync Reducer, async Effect, and child Connector update the UI',
      (WidgetTester tester) async {
    await tester.pumpWidget(const FishReduxDemoApp());
    await tester.pump(); // post-frame initState lifecycle
    await tester.pump();

    expect(find.byKey(const Key('parentCount')), findsOneWidget);
    expect(find.text('0'), findsWidgets);
    expect(find.text('status: ready'), findsOneWidget);
    expect(find.byKey(const Key('childLikes')), findsOneWidget);
    expect(find.text('likes: 0'), findsOneWidget);

    await tester.tap(find.byKey(const Key('syncIncrementButton')));
    await tester.pump();
    expect(find.text('1'), findsOneWidget);
    expect(find.textContaining('Reducer → State'), findsWidgets);

    await tester.tap(find.byKey(const Key('asyncIncrementButton')));
    await tester.pump();
    expect(find.text('status: effect: waiting 1500ms'), findsOneWidget);
    expect(find.textContaining('Effect intercepted'), findsWidgets);

    await tester.pump(const Duration(milliseconds: 1500));
    await tester.pump();
    expect(find.text('2'), findsOneWidget);
    expect(find.text('status: ready'), findsOneWidget);

    await tester.tap(find.byKey(const Key('childLikeButton')));
    await tester.pump();
    expect(find.text('likes: 1'), findsOneWidget);
    expect(find.textContaining('Connector.set'), findsWidgets);
  });
}
