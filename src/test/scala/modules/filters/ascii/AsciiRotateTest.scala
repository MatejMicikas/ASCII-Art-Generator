package modules.filters.ascii

import models.image.AsciiImage
import org.scalatest.funsuite.AnyFunSuite

class AsciiRotateTest extends AnyFunSuite {

  private def ascii(lines: Vector[String]): AsciiImage =
    AsciiImage.fromLines(lines)

  // ------------ ROTATE 90 ------------

  test("Rotate90 rotates image 90 degrees clockwise") {
    val img = ascii(
      Vector(
        "AB",
        "CD",
        "EF"
      )
    )

    val filter = new Rotate90()
    val rotated = filter.apply(img)

    val expected = ascii(
      Vector(
        "ECA",
        "FDB"
      )
    )

    assert(rotated.size.width == expected.size.width)
    assert(rotated.size.height == expected.size.height)
    assert(rotated.asString == expected.asString)
  }

  // ---------- ROTATE 180 ----------

  test("Rotate180 rotates image 180 degrees") {
    val img = ascii(
      Vector(
        "AB",
        "CD",
        "EF"
      )
    )

    val filter = new Rotate180()
    val rotated = filter.apply(img)

    val expected = ascii(
      Vector(
        "FE",
        "DC",
        "BA"
      )
    )

    assert(rotated.size.width == expected.size.width)
    assert(rotated.size.height == expected.size.height)
    assert(rotated.asString == expected.asString)
  }

  // ---------- ROTATE 270 ----------

  test("Rotate270 rotates image 270 degrees clockwise (90 counter-clockwise)") {
    val img = ascii(
      Vector(
        "AB",
        "CD",
        "EF"
      )
    )

    val filter = new Rotate270()
    val rotated = filter.apply(img)

    val expected = ascii(
      Vector(
        "BDF",
        "ACE"
      )
    )

    assert(rotated.size.width == expected.size.width)
    assert(rotated.size.height == expected.size.height)
    assert(rotated.asString == expected.asString)
  }

}
