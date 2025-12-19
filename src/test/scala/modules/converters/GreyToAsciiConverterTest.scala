package modules.converters

import models.image.{GreyImage, GreyPixel}
import models.table.AsciiTable
import org.scalatest.funsuite.AnyFunSuite

class GreyToAsciiConverterTest extends AnyFunSuite {

  private object TestTable extends AsciiTable {

    override def charForValue(value: Int): Char =
      if (value < 128) '.' else '#'
  }

  test("GreyToAsciiConverter uses provided table for mapping") {
    val grey =
      GreyImage.fromRows(Vector(Vector(GreyPixel(0), GreyPixel(200))))

    val ascii = new GreyToAsciiConverter(TestTable).convert(grey)

    assert(ascii.asString == ".#")
  }
}
