package modules.exporters.ascii

import models.error.BusinessError
import models.error.BusinessError.ExportFailed
import models.image.AsciiImage
import org.scalatest.funsuite.AnyFunSuite

import java.io.{ByteArrayOutputStream, PrintStream}
import java.nio.charset.StandardCharsets

class ConsoleAsciiExporterTest extends AnyFunSuite {

  test("ConsoleAsciiExporter prints ascii to stdout") {
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    val baos = new ByteArrayOutputStream()
    val out = new PrintStream(baos)

    val exporter = new ConsoleAsciiExporter(out)

    exporter.output(img).fold(err => ExportFailed(err.message), _ => ())

    val printed = baos.toString(StandardCharsets.UTF_8)
    assert(printed == "AB\nCD")
  }
}
