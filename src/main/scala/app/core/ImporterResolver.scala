package app.core

import app.pipeline.ImageSource
import app.pipeline.ImageSource.{File, Random}
import models.error.BusinessError
import models.error.BusinessError.{MissingFileExtension, UnsupportedImageFormat}
import models.image.RgbImage
import modules.importers.image.{ImageIoFileImporter, RandomImageImporter}

import java.nio.file.Path

final class ImporterResolver(
  fileImporterFactories: Vector[Path => ImageIoFileImporter]
) {

  def load(source: ImageSource): Either[BusinessError, RgbImage] =
    source match {
      case File(path) =>
        resolveFileImporter(path).flatMap(_.load())

      case Random(seedOpt) =>
        new RandomImageImporter(seedOpt).load()
    }

  private def resolveFileImporter(
    path: Path
  ): Either[BusinessError, ImageIoFileImporter] =
    extensionWithDot(path) match
      case None =>
        Left(MissingFileExtension(path.toString))

      case Some(ext) =>
        val maybe = fileImporterFactories
          .map(_(path))
          .find(_.allowedExtensions.contains(ext))

        maybe.toRight(UnsupportedImageFormat(ext))

  private def extensionWithDot(path: Path): Option[String] = {
    val name = path.getFileName.toString
    val idx = name.lastIndexOf('.')
    if (idx < 0) None else Some(name.substring(idx).toLowerCase)
  }
}
