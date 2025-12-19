package models.image

final class AsciiImage private (
  val size: ImageSize,
  private val chars: Vector[String]
) {

  require(
    chars.length == size.height && chars.forall(_.length == size.width),
    s"Pixel matrix dimensions do not match size $size"
  )

  def asString: String =
    chars.mkString("\n")

  def charAt(x: Int, y: Int): Char =
    require(0 <= x && x < size.width, s"x out of bounds $x")
    require(0 <= y && y < size.height, s"y out of bounds $y")
    chars(y)(x)

  def lineAt(y: Int): String =
    require(0 <= y && y < size.height)
    chars(y)
}

object AsciiImage {

  def fromLines(lines: Vector[String]): AsciiImage =
    val height = lines.length
    val width = if height == 0 then 0 else lines.head.length

    require(lines.forall(_.length == width), "All lines must have same length")

    val size = ImageSize(width, height)
    new AsciiImage(size, lines)
}
