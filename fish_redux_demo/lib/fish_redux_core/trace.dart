/// Records the live dispatch path so the demo (and tests) can show
/// View → Effect → Reducer → State and Child → Connector.set → State.
class DispatchTrace {
  final List<String> _lines = <String>[];

  List<String> get lines => List<String>.unmodifiable(_lines);

  void add(String line) {
    _lines.add(line);
    if (_lines.length > 24) {
      _lines.removeAt(0);
    }
  }

  void clear() => _lines.clear();
}
