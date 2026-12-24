import 'package:material_ui/material_ui.dart';

import 'counter_page/page.dart';

void main() {
  runApp(const FishReduxDemoApp());
}

class FishReduxDemoApp extends StatelessWidget {
  const FishReduxDemoApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Fish Redux Demo',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.teal),
        useMaterial3: true,
      ),
      home: CounterPage().buildPage(),
    );
  }
}
