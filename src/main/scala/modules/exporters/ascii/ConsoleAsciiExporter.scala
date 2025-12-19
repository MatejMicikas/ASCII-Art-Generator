package modules.exporters.ascii

import models.error.BusinessError
import models.error.BusinessError.ExportFailed
import models.image.AsciiImage

import java.io.PrintStream

final class ConsoleAsciiExporter(out: PrintStream) extends AsciiExporter:

  override def output(image: AsciiImage): Either[BusinessError, Unit] =
    try
      out.print(image.asString)
      Right(())
    catch
      case ex: Exception =>
        Left(
          ExportFailed(s"Failed to write ASCII to console: ${ex.getMessage}")
        )
