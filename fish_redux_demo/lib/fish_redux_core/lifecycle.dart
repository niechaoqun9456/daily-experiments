/// Page / Component lifecycle intents. Fish Redux delivers these as Actions so
/// Effect can run setup and teardown the same way it handles user events.
enum Lifecycle {
  initState,
  dispose,
}
