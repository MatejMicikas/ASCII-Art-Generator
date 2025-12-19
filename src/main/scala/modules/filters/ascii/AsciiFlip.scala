package modules.filters.ascii

import models.image.AsciiImage
import modules.filters.Filter

trait AsciiFlip extends Filter[AsciiImage]

class FlipX extends AsciiFlip {

  override def apply(image: AsciiImage): AsciiImage = {
    val height = image.size.height

    val newLines = Vector
      .tabulate(height) { newY =>
        image.lineAt(height - 1 - newY)
      }

    AsciiImage.fromLines(newLines)
  }
}

class FlipY extends AsciiFlip {

  override def apply(image: AsciiImage): AsciiImage = {
    val height = image.size.height

    val newLines = Vector
      .tabulate(height) { newY =>
        image.lineAt(newY).reverse
      }

    AsciiImage.fromLines(newLines)
  }
}
