package modules.exporters.ascii

import models.error.BusinessError
import models.error.BusinessError.ExportFailed
import models.image.AsciiImage

import java.nio.charset.StandardCharsets
import java.nio.file.{Files, Path}

final class FileAsciiExporter(val path: Path) extends AsciiExporter:

  override def output(image: AsciiImage): Either[BusinessError, Unit] =
    try
      Files.writeString(path, image.asString, StandardCharsets.UTF_8)
      Right(())
    catch
      case ex: Exception =>
        Left(
          ExportFailed(
            s"Failed to write ASCII file to $path: ${ex.getMessage}"
          )
        )
