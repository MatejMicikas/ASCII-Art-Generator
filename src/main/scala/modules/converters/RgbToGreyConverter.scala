package modules.converters

import models.image.{GreyImage, GreyPixel, RgbImage}

final class RgbToGreyConverter extends Converter[RgbImage, GreyImage] {

  override def convert(rgbImage: RgbImage): GreyImage = {
    val width = rgbImage.size.width
    val height = rgbImage.size.height

    val rows: Vector[Vector[GreyPixel]] = Vector.tabulate(height, width) {
      (y, x) =>
        val pxl = rgbImage.pixelAt(x, y)

        val greyScale =
          (0.3 * pxl.red) + (0.59 * pxl.green) + (0.11 * pxl.blue)
        val greyScaleRound = greyScale.round.toInt.max(0).min(255)

        GreyPixel(greyScaleRound)
    }

    GreyImage.fromRows(rows)
  }
}
