package modules.converters

import models.image.{AsciiImage, GreyImage, RgbImage}

final class RgbToAsciiConverter(
  rgbToGrey: Converter[RgbImage, GreyImage],
  greyToAscii: Converter[GreyImage, AsciiImage]
) extends Converter[RgbImage, AsciiImage] {

  override def convert(rgbImage: RgbImage): AsciiImage =
    val greyImage = rgbToGrey.convert(rgbImage)
    val asciiImage = greyToAscii.convert(greyImage)
    asciiImage
}
