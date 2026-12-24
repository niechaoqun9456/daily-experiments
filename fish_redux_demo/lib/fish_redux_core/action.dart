/// Action is a plain "intent" object: a type plus an optional payload.
/// Views dispatch Actions; Effects and Reducers decide what to do with them.
class Action {
  const Action(this.type, {this.payload});

  final Object type;
  final Object? payload;

  @override
  String toString() => payload == null ? 'Action($type)' : 'Action($type, $payload)';
}

/// Send an intent into the Fish Redux pipeline.
typedef Dispatch = Object? Function(Action action);

/// Read the latest state of type [T].
typedef Get<T> = T Function();
