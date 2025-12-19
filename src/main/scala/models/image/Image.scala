package models.image

trait Image[+P]:
  def size: ImageSize
  def pixelAt(x: Int, y: Int): P
