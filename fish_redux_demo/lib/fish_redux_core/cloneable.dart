/// Mutable Fish Redux state clones itself so a Reducer can return a new instance
/// without mutating the previous one. The framework uses identity to decide
/// whether the view should rebuild.
abstract class Cloneable<T> {
  T clone();
}
