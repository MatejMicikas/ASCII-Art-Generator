package modules.filters.ascii

import models.image.AsciiImage

class Rotate180 extends AsciiRotate {

  override def apply(image: AsciiImage): AsciiImage = {
    val width = image.size.width
    val height = image.size.height

    val newLines = Vector.tabulate(height) { yPrime =>
      val chars =
        (0 until width).map { xPrime =>
          val srcX = width - 1 - xPrime
          val srcY = height - 1 - yPrime
          image.charAt(srcX, srcY)
        }
      chars.mkString
    }

    AsciiImage.fromLines(newLines)
  }
}
