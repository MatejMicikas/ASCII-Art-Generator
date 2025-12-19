package app.core

import app.pipeline.OutputTarget
import models.error.BusinessError.ExportFailed
import models.image.AsciiImage
import org.scalatest.funsuite.AnyFunSuite

import java.io.{ByteArrayOutputStream, PrintStream}
import java.nio.charset.StandardCharsets
import java.nio.file.Files

class OutputServiceTest extends AnyFunSuite {

  test("writes ASCII to console") {
    val baos = new ByteArrayOutputStream()
    val out = new PrintStream(baos)

    val service = new OutputService(out)
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    service
      .write(img, Vector(OutputTarget.Console))
      .fold(err => fail(err.message), _ => ())

    val printed = baos.toString(StandardCharsets.UTF_8)
    assert(printed == "AB\nCD")
  }

  test("writes ASCII to file") {
    val tmp = Files.createTempFile("ascii-", ".txt")

    val service =
      new OutputService(new PrintStream(new ByteArrayOutputStream()))
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    service
      .write(img, Vector(OutputTarget.File(tmp)))
      .fold(err => fail(err.message), _ => ())

    val content = Files.readString(tmp)
    assert(content == "AB\nCD")
  }

  test("stops on first error (does not continue to next output)") {
    val baos = new ByteArrayOutputStream()
    val out = new PrintStream(baos)

    val service = new OutputService(out)
    val img = AsciiImage.fromLines(Vector("AB", "CD"))

    val dir = Files.createTempDirectory("ascii-dir-")
    val res =
      service.write(img, Vector(OutputTarget.File(dir), OutputTarget.Console))

    res match
      case Left(ExportFailed(_)) => ()
      case other                 => fail(s"Expected ExportFailed, got: $other")

    assert(
      baos.toString(StandardCharsets.UTF_8).isEmpty
    )
  }
}
