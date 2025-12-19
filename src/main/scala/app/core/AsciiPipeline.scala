package app.core

import app.pipeline.Plan
import models.image.{AsciiImage, GreyImage, RgbImage}
import modules.converters.{GreyToAsciiConverter, RgbToGreyConverter}
import modules.filters.Filter

final class AsciiPipeline(
  rgbToGrey: RgbToGreyConverter
) {

  def run(rgb: RgbImage, plan: Plan): AsciiImage =
    val grey0 = rgbToGrey.convert(rgb)
    val grey1 = applyGreyFilters(grey0, plan.greyFilters)
    val ascii0 = new GreyToAsciiConverter(plan.table).convert(grey1)
    val ascii1 = applyAsciiFilters(ascii0, plan.asciiFilters)
    ascii1

  private def applyGreyFilters(
    img: GreyImage,
    filters: Vector[Filter[GreyImage]]
  ): GreyImage =
    filters.foldLeft(img)((img, f) => f.apply(img))

  private def applyAsciiFilters(
    img: AsciiImage,
    filters: Vector[Filter[AsciiImage]]
  ): AsciiImage =
    filters.foldLeft(img)((img, f) => f.apply(img))

}
