package models.image

abstract class MatrixImage[+P](
  val size: ImageSize,
  protected val pixels: Vector[Vector[P]]
) extends Image[P] {

  require(
    pixels.length == size.height && pixels.forall(_.length == size.width),
    s"Pixel matrix dimensions do not match size $size"
  )

  override def pixelAt(x: Int, y: Int): P =
    require(0 <= x && x < size.width, s"x out of bounds $x")
    require(0 <= y && y < size.height, s"y out of bounds $y")
    pixels(y)(x)
}
