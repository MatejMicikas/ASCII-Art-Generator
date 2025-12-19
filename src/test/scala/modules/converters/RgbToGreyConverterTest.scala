package modules.converters

import models.image.{RgbImage, RgbPixel}
import org.scalatest.funsuite.AnyFunSuite

class RgbToGreyConverterTest extends AnyFunSuite {

  test("RgbToGreyConverter uses weighted formula and clamps to 0..255") {
    val rgb = RgbImage.fromRows(Vector(Vector(RgbPixel(100, 200, 50))))

    val grey = new RgbToGreyConverter().convert(rgb)
    val intensity = grey.pixelAt(0, 0).intensity

    val expected = (0.3 * 100) + (0.59 * 200) + (0.11 * 50)
    val expectedRound = expected.round.toInt.max(0).min(255)

    assert(intensity == expectedRound)
  }

}
