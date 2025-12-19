package modules.converters

import models.image.{RgbImage, RgbPixel}
import models.table.BourkeAsciiTable
import org.scalatest.funsuite.AnyFunSuite

class RgbToAsciiConverterTest extends AnyFunSuite {

  test("RgbToAsciiConverter composes rgb->grey and grey->ascii") {
    val rgb = RgbImage.fromRows(
      Vector(
        Vector(RgbPixel(0, 0, 0)) // black
      )
    )

    val conv = new RgbToAsciiConverter(
      new RgbToGreyConverter(),
      new GreyToAsciiConverter(BourkeAsciiTable)
    )

    val ascii = conv.convert(rgb)

    assert(ascii.size.width == 1)
    assert(ascii.size.height == 1)
    assert(ascii.asString.length == 1)
  }
}
