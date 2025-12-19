package models.image

final case class ImageSize(width: Int, height: Int):
  def area: Int = width * height
  def isEmpty: Boolean = width == 0 || height == 0
