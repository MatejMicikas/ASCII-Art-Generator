package modules.filters.ascii

import models.image.AsciiImage
import org.scalatest.funsuite.AnyFunSuite

class AsciiScaleTest extends AnyFunSuite {

  private def ascii(lines: Vector[String]): AsciiImage =
    AsciiImage.fromLines(lines)

  test("Scale1 returns the same image") {
    val img = ascii(
      Vector(
        "AB",
        "CD"
      )
    )

    val scaled = new Scale1().apply(img)

    assert(scaled.size.width == img.size.width)
    assert(scaled.size.height == img.size.height)
    assert(scaled.asString == img.asString)
  }

  test("Scale025 scales 2x2 image to 1x1 using top-left pixel") {
    val img = ascii(
      Vector(
        "AB",
        "CD"
      )
    )

    val scaled = new Scale025().apply(img)

    val expected = ascii(Vector("A"))

    assert(scaled.size.width == expected.size.width)
    assert(scaled.size.height == expected.size.height)
    assert(scaled.asString == expected.asString)
  }

  test("Scale4 scales 2x2 image to 4x4 by repeating pixels") {
    val img = ascii(
      Vector(
        "AB",
        "CD"
      )
    )

    val scaled = new Scale4().apply(img)

    val expected = ascii(Vector("AABB", "AABB", "CCDD", "CCDD"))

    assert(scaled.size.width == expected.size.width)
    assert(scaled.size.height == expected.size.height)
    assert(scaled.asString == expected.asString)
  }

  test("Scale01 scales 10x10 image to 3x3") {
    val lines = Vector.fill(10)("0123456789")
    val img = ascii(lines)

    val scaled = new Scale01().apply(img)

    // 10 * sqrt(0.1) ≈ 3.16 -> toInt = 3, takže 3x3
    assert(scaled.size.width == 3)
    assert(scaled.size.height == 3)

    // srcX, srcY
    //   0 -> (0 / 0.316) = 0      -> 0
    //   1 -> (1 / 0.316) ≈ 3.16   -> 3
    //   2 -> (2 / 0.316) ≈ 6.32   -> 6
    val expected = ascii(Vector("036", "036", "036"))

    assert(scaled.asString == expected.asString)
  }
}
