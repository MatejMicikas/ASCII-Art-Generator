package modules.filters.ascii

import models.image.AsciiImage

class Rotate270 extends AsciiRotate {

  override def apply(image: AsciiImage): AsciiImage = {
    val width = image.size.width
    val height = image.size.height

    val newLines = Vector.tabulate(width) { yPrime =>
      val chars =
        (0 until height).map { xPrime =>
          val srcX = width - 1 - yPrime
          val srcY = xPrime
          image.charAt(srcX, srcY)
        }
      chars.mkString
    }

    AsciiImage.fromLines(newLines)
  }
}
