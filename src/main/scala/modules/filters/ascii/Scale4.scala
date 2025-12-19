package modules.filters.ascii

import models.image.AsciiImage

class Scale4 extends AsciiScale {

  override def apply(image: AsciiImage): AsciiImage = {
    val width = image.size.width
    val height = image.size.height

    val newLines = Vector
      .tabulate(height) { y =>
        val scaledLine =
          (0 until width).map { x =>
            val char = image.charAt(x, y)
            s"$char$char"
          }.mkString
        Vector(scaledLine, scaledLine)
      }
      .flatten

    AsciiImage.fromLines(newLines)
  }
}
