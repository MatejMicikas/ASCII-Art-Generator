package modules.filters.grey

import models.image.{GreyImage, GreyPixel}
import org.scalatest.funsuite.AnyFunSuite

class GreyFiltersTest extends AnyFunSuite {

  private def grey(rows: Vector[Vector[Int]]): GreyImage =
    GreyImage.fromRows(
      rows.map(_.map(GreyPixel.apply))
    )

  // ------------ INVERT ------------

  test("GreyInvert inverts greyscale values with 0..255 clamp") {
    val img = grey(
      Vector(
        Vector(0, 50),
        Vector(200, 255)
      )
    )

    val filter = new GreyInvert()
    val out = filter.apply(img)

    assert(out.pixelAt(0, 0).intensity == 255)
    assert(out.pixelAt(1, 0).intensity == 205)
    assert(out.pixelAt(0, 1).intensity == 55)
    assert(out.pixelAt(1, 1).intensity == 0)
  }

  // ------------ BRIGHTNESS ------------

  test("GreyBrightness adds delta and clamps to 0..255") {
    val img = grey(
      Vector(
        Vector(0, 10),
        Vector(245, 255)
      )
    )

    val plus10 = new GreyBrightness(+10)
    val minus20 = new GreyBrightness(-20)

    val brighter = plus10.apply(img)
    val darker = minus20.apply(img)

    assert(brighter.pixelAt(0, 0).intensity == 10)
    assert(brighter.pixelAt(1, 0).intensity == 20)
    assert(brighter.pixelAt(0, 1).intensity == 255) // 245 + 10 -> clamp na 255
    assert(brighter.pixelAt(1, 1).intensity == 255) // 255 + 10 -> clamp na 255

    assert(darker.pixelAt(0, 0).intensity == 0) // 0 - 20 -> clamp na 0
    assert(darker.pixelAt(1, 0).intensity == 0) // 10 - 20 -> clamp na 0
    assert(darker.pixelAt(0, 1).intensity == 225)
    assert(darker.pixelAt(1, 1).intensity == 235)
  }
}
