package models.image

import org.scalatest.funsuite.AnyFunSuite

class GreyImageTest extends AnyFunSuite {

  test("fromRows sets size and pixels correctly") {
    val rows = Vector(
      Vector(GreyPixel(0), GreyPixel(10)),
      Vector(GreyPixel(20), GreyPixel(30))
    )

    val img = GreyImage.fromRows(rows)

    assert(img.size.width == 2)
    assert(img.size.height == 2)

    assert(img.pixelAt(0, 0) == GreyPixel(0))
    assert(img.pixelAt(1, 0) == GreyPixel(10))
    assert(img.pixelAt(0, 1) == GreyPixel(20))
    assert(img.pixelAt(1, 1) == GreyPixel(30))
  }

  test("fromRows fails when row lengths differ") {
    val rows = Vector(
      Vector(GreyPixel(0), GreyPixel(10)),
      Vector(GreyPixel(20))
    )

    val ex = intercept[IllegalArgumentException] {
      GreyImage.fromRows(rows)
    }
    assert(ex.getMessage.contains("All rows must have same length"))
  }

  test("pixelAt throws exception for invalid coordinates") {
    val rows = Vector(
      Vector(GreyPixel(0), GreyPixel(10))
    )
    val img = GreyImage.fromRows(rows)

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
