package models.image

final class GreyImage private (
  size: ImageSize,
  pixels: Vector[Vector[GreyPixel]]
) extends MatrixImage[GreyPixel](size, pixels)

object GreyImage {

  def fromRows(rows: Vector[Vector[GreyPixel]]): GreyImage =
    val height = rows.length
    val width = if height == 0 then 0 else rows.head.length

    require(rows.forall(_.length == width), "All rows must have same length")

    val size = ImageSize(width, height)
    new GreyImage(size, rows)
}
