package app.core

import app.pipeline.Plan
import models.error.BusinessError
import models.image.AsciiImage

final class AsciiArtApp(
  importerResolver: ImporterResolver,
  pipeline: AsciiPipeline,
  outputService: OutputService
) {

  def run(plan: Plan): Either[BusinessError, AsciiImage] =
    for {
      rgb <- importerResolver.load(plan.source)
      ascii = pipeline.run(rgb, plan)
      _ <- outputService.write(ascii, plan.outputs)
    } yield ascii
}
