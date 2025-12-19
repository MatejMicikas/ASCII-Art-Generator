package modules.filters

trait Filter[T] {
  def apply(image: T): T
}
