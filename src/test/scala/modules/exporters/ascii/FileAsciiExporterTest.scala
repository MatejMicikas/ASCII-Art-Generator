package modules.exporters.ascii

import models.image.AsciiImage
import org.scalatest.funsuite.AnyFunSuite

import java.nio.charset.StandardCharsets
import java.nio.file.Files

class FileAsciiExporterTest extends AnyFunSuite {

  test("FileAsciiExporter writes ascii content to file") {
    val tmp = Files.createTempFile("asciiart-", ".txt")
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    val exporter = new FileAsciiExporter(tmp)
    assert(exporter.output(img).isRight)

    val content = Files.readString(tmp, StandardCharsets.UTF_8)
    assert(content == "AB\nCD")
  }
}
