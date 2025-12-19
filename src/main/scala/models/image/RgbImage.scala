package models.image

final class RgbImage private (
  size: ImageSize,
  pixels: Vector[Vector[RgbPixel]]
) extends MatrixImage[RgbPixel](size, pixels)

object RgbImage {

  def fromRows(rows: Vector[Vector[RgbPixel]]): RgbImage =
    val height = rows.length
    val width = if height == 0 then 0 else rows.head.length

    require(rows.forall(_.length == width), "All rows must have same length")

    val size = ImageSize(width, height)
    new RgbImage(size, rows)
}
