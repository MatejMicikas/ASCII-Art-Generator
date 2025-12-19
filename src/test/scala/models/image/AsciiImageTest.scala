package models.image

import org.scalatest.funsuite.AnyFunSuite

class AsciiImageTest extends AnyFunSuite {

  test("fromLines sets size correctly and preserves characters") {
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    assert(img.size.width == 2)
    assert(img.size.height == 2)

    assert(img.charAt(0, 0) == 'A')
    assert(img.charAt(1, 0) == 'B')
    assert(img.charAt(0, 1) == 'C')
    assert(img.charAt(1, 1) == 'D')
  }

  test("asString joins lines with newline") {
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    assert(img.asString == "AB\nCD")
  }

  test("fromLines fails when lines have different length") {
    val ex = intercept[IllegalArgumentException] {
      AsciiImage.fromLines(
        Vector(
          "ABC",
          "DE"
        )
      )
    }
    assert(ex.getMessage.contains("All lines must have same length"))
  }

  test("charAt throws exception when coordinates are out of bounds") {
    val img = AsciiImage.fromLines(
      Vector(
        "AB",
        "CD"
      )
    )

    intercept[IllegalArgumentException] {
      img.charAt(2, 0) // x out of bounds
    }

    intercept[IllegalArgumentException] {
      img.charAt(0, 2) // y out of bounds
    }
  }
}
