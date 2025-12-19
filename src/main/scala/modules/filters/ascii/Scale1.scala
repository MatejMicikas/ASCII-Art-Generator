package modules.filters.ascii

import models.image.AsciiImage

class Scale1 extends AsciiScale {

  override def apply(image: AsciiImage): AsciiImage = image
}
