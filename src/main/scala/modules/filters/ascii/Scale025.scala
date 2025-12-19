package modules.filters.ascii

import models.image.AsciiImage

class Scale025 extends AsciiScale {

  override def apply(image: AsciiImage): AsciiImage = {
    val width = image.size.width
    val height = image.size.height

    val newWidth = math.max(1, width / 2)
    val newHeight = math.max(1, height / 2)

    val newLines = Vector.tabulate(newHeight) { yPrime =>
      (0 until newWidth).map { xPrime =>
        val srcX = xPrime * 2
        val srcY = yPrime * 2
        image.charAt(srcX, srcY)
      }.mkString
    }

    AsciiImage.fromLines(newLines)
  }
}
