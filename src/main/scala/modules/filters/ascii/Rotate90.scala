package modules.filters.ascii

import models.image.AsciiImage

class Rotate90 extends AsciiRotate {

  override def apply(image: AsciiImage): AsciiImage = {
    val width = image.size.width
    val height = image.size.height

    val newLines = Vector.tabulate(width) { yPrime =>
      val chars =
        (0 until height).map { xPrime =>
          val srcX = yPrime
          val srcY = height - 1 - xPrime
          image.charAt(srcX, srcY)
        }
      chars.mkString
    }

    AsciiImage.fromLines(newLines)
  }
}
