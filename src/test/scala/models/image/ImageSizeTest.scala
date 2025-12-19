package models.image

import org.scalatest.funsuite.AnyFunSuite

class ImageSizeTest extends AnyFunSuite {

  test("area returns width * height") {
    val size = ImageSize(10, 5)
    assert(size.area == 50)
  }

  test("isEmpty is true when width is 0 or height is 0") {
    assert(ImageSize(0, 10).isEmpty)
    assert(ImageSize(10, 0).isEmpty)
    assert(ImageSize(0, 0).isEmpty)
  }

  test("isEmpty is false when both width and height are positive") {
    assert(!ImageSize(3, 2).isEmpty)
  }
}
