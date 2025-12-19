package app.pipeline

import models.image.{AsciiImage, GreyImage}
import models.table.AsciiTable
import modules.filters.Filter

final case class Plan(
  source: ImageSource,
  table: AsciiTable,
  greyFilters: Vector[Filter[GreyImage]],
  asciiFilters: Vector[Filter[AsciiImage]],
  outputs: Vector[OutputTarget]
)
