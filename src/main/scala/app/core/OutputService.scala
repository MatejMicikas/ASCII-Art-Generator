package app.core

import app.pipeline.OutputTarget
import models.error.BusinessError
import models.image.AsciiImage
import modules.exporters.ascii.{AsciiExporter, ConsoleAsciiExporter, FileAsciiExporter}

import java.io.PrintStream

class OutputService(consoleOut: PrintStream) {

  def write(
    image: AsciiImage,
    outputs: Vector[OutputTarget]
  ): Either[BusinessError, Unit] =
    outputs.foldLeft[Either[BusinessError, Unit]](Right(())) { case (acc, target) =>
      acc.flatMap(_ => exporterFor(target).output(image))
    }

  private def exporterFor(target: OutputTarget): AsciiExporter =
    target match {
      case OutputTarget.Console =>
        new ConsoleAsciiExporter(consoleOut)
      case OutputTarget.File(path) =>
        new FileAsciiExporter(path)
    }
}
