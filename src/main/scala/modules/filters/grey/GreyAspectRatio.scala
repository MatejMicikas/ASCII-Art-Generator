package modules.filters.grey

import models.image.GreyImage
import modules.filters.Filter

class GreyAspectRatio(fontX: Int, fontY: Int) extends Filter[GreyImage] {

  override def apply(image: GreyImage): GreyImage = {
    val width = image.size.width
    val height = image.size.height

    val newHeight =
      math
        .max(
          1,
          Math.round(height.toDouble * fontX.toDouble / fontY.toDouble).toInt
        )

    val rows = Vector.tabulate(newHeight, width) { (newY, x) =>
      val srcY = math.min(
        height - 1,
        math
          .round(
            newY.toDouble * (height - 1).toDouble / math.max(1, newHeight - 1)
          )
          .toInt
      )

      image.pixelAt(x, srcY)
    }

    GreyImage.fromRows(rows)
  }
}
