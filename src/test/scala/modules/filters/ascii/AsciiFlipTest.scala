package modules.filters.ascii

import models.image.AsciiImage
import org.scalatest.funsuite.AnyFunSuite

class AsciiFlipTest extends AnyFunSuite {

  private def ascii(lines: Vector[String]): AsciiImage =
    AsciiImage.fromLines(lines)

  test("FlipX flips image on x-axis (vertically)") {
    val img = ascii(
      Vector(
        "AB",
        "CD"
      )
    )

    val filter = new FlipX()
    val flipped = filter.apply(img)

    val expected = ascii(
      Vector(
        "CD",
        "AB"
      )
    )

    assert(flipped.size.width == expected.size.width)
    assert(flipped.size.height == expected.size.height)
    assert(flipped.asString == expected.asString)
  }

  test("FlipY flips image on y-axis (horizontally)") {
    val img = ascii(
      Vector(
        "AB",
        "CD"
      )
    )

    val filter = new FlipY()
    val flipped = filter.apply(img)

    val expected = ascii(
      Vector(
        "BA",
        "DC"
      )
    )

    assert(flipped.size.width == expected.size.width)
    assert(flipped.size.height == expected.size.height)
    assert(flipped.asString == expected.asString)
  }
}
