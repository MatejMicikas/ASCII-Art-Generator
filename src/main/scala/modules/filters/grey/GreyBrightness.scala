package modules.filters.grey

import models.image.{GreyImage, GreyPixel}
import modules.filters.Filter

class GreyBrightness(val delta: Int) extends Filter[GreyImage] {

  override def apply(image: GreyImage): GreyImage = {
    val width = image.size.width
    val height = image.size.height

    val rows = Vector.tabulate(height, width) { (y, x) =>
      val pxl = image.pixelAt(x, y)
      val newIntensity = (pxl.intensity + delta).max(0).min(255)
      GreyPixel(newIntensity)
    }

    GreyImage.fromRows(rows)
  }
}
