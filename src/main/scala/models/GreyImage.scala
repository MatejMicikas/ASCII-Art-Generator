package models

final class GreyImage private (
  val size: ImageSize,
  private val pixels: Vector[Vector[GreyPixel]]
):

  require(
    pixels.length == size.height && pixels.forall(_.length == size.width),
    s"Pixel matrix dimensions do not match size $size"
  )

  def pixelAt(x: Int, y: Int): GreyPixel =
    require(0 <= x && x <= size.width, s"x out of bounds $x")
    require(0 <= y && y <= size.height, s"y out of bounds $y")
    pixels(y)(x)

  object GreyImage:

    def fromRows(rows: Vector[Vector[GreyPixel]]): GreyImage =
      val height = rows.length
      val width = if height == 0 then 0 else rows.head.length
      val size = ImageSize(width, height)
      require(rows.forall(_.length == width), "All rows must have same length")
      new GreyImage(size, rows)
