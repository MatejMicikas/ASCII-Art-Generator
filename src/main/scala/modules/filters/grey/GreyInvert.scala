package modules.filters.grey

import models.image.{GreyImage, GreyPixel}
import modules.filters.Filter

class GreyInvert extends Filter[GreyImage] {

  override def apply(image: GreyImage): GreyImage = {
    val width = image.size.width
    val height = image.size.height

    val rows = Vector.tabulate(height, width) { (y, x) =>
      val pxl = image.pixelAt(x, y)
      GreyPixel(255 - pxl.intensity)
    }

    GreyImage.fromRows(rows)
  }
}
