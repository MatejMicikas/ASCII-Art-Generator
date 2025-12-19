package modules.converters

import models.image.{AsciiImage, GreyImage}
import models.table.AsciiTable

final class GreyToAsciiConverter(table: AsciiTable)
    extends Converter[GreyImage, AsciiImage] {

  override def convert(greyImage: GreyImage): AsciiImage = {
    val width = greyImage.size.width
    val height = greyImage.size.height

    val lines: Vector[String] = Vector.tabulate(height) { y =>
      val lineChars = (0 until width).map { x =>
        val pxl = greyImage.pixelAt(x, y)
        val intensity = pxl.intensity

        table.charForValue(intensity)
      }
      lineChars.mkString
    }

    AsciiImage.fromLines(lines)
  }
}
