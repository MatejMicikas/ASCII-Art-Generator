package models.image

import org.scalatest.funsuite.AnyFunSuite

class RgbImageTest extends AnyFunSuite {

  test("fromRows sets size and pixels correctly") {
    val rows = Vector(
      Vector(RgbPixel(255, 0, 0), RgbPixel(0, 255, 0)),
      Vector(RgbPixel(0, 0, 255), RgbPixel(128, 128, 128))
    )

    val img = RgbImage.fromRows(rows)

    assert(img.size.width == 2)
    assert(img.size.height == 2)

    assert(img.pixelAt(0, 0) == RgbPixel(255, 0, 0))
    assert(img.pixelAt(1, 0) == RgbPixel(0, 255, 0))
    assert(img.pixelAt(0, 1) == RgbPixel(0, 0, 255))
    assert(img.pixelAt(1, 1) == RgbPixel(128, 128, 128))
  }

  test("fromRows fails when row lengths differ") {
    val rows = Vector(
      Vector(RgbPixel(255, 0, 0), RgbPixel(0, 255, 0)),
      Vector(RgbPixel(0, 0, 255))
    )

    val ex = intercept[IllegalArgumentException] {
      RgbImage.fromRows(rows)
    }
    assert(ex.getMessage.contains("All rows must have same length"))
  }

  test("pixelAt throws exception for invalid coordinates") {
    val rows = Vector(
      Vector(RgbPixel(255, 0, 0), RgbPixel(0, 255, 0))
    )
    val img = RgbImage.fromRows(rows)

    intercept[IllegalArgumentException] {
      img.pixelAt(-1, 0)
    }

    intercept[IllegalArgumentException] {
      img.pixelAt(2, 0)
    }

    intercept[IllegalArgumentException] {
      img.pixelAt(0, 1)
    }
  }
}
