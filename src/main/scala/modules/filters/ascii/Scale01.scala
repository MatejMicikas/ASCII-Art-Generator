package modules.filters.ascii

import models.image.AsciiImage

class Scale01 extends AsciiScale {

  override def apply(image: AsciiImage): AsciiImage = {
    val width = image.size.width
    val height = image.size.height

    val factor = math.sqrt(0.1)
    val newWidth = math.max(1, (width * factor).toInt)
    val newHeight = math.max(1, (height * factor).toInt)

    val newLines = Vector.tabulate(newHeight) { yPrime =>
      (0 until newWidth).map { xPrime =>
        val srcXRaw = (xPrime / factor).toInt
        val srcYRaw = (yPrime / factor).toInt

        val srcX = math.min(srcXRaw, width - 1)
        val srcY = math.min(srcYRaw, height - 1)
        image.charAt(srcX, srcY)
      }.mkString
    }

    AsciiImage.fromLines(newLines)
  }
}
