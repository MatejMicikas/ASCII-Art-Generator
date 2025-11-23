package models

final class AsciiImage private (
  val size: ImageSize,
  private val pixels: Vector[Vector[Char]]
):

  require(
    pixels.length == size.height && pixels.forall(_.length == size.width),
    s"Pixel matrix dimensions do not match size $size"
  )

  def pixelAt(x: Int, y: Int): Char =
    require(0 <= x && x <= size.width, s"x out of bounds $x")
    require(0 <= y && y <= size.height, s"y out of bounds $y")
    pixels(y)(x)

  object AsciiImage:

    def fromRows(rows: Vector[Vector[Char]]): AsciiImage =
      val height = rows.length
      val width = if height == 0 then 0 else rows.head.length
      val size = ImageSize(width, height)
      require(rows.forall(_.length == width), "All rows must have same length")
      new AsciiImage(size, rows)
