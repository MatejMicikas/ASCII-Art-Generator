package app.core

import app.pipeline.{ImageSource, OutputTarget, Plan}
import models.table.BourkeAsciiTable
import modules.converters.RgbToGreyConverter
import modules.importers.image.PngImageImporter
import org.scalatest.funsuite.AnyFunSuite

import java.awt.Color
import java.awt.image.BufferedImage
import java.io.{ByteArrayOutputStream, PrintStream}
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import javax.imageio.ImageIO

class AsciiArtAppTest extends AnyFunSuite {

  test("AsciiArtApp runs pipeline and writes ASCII to console") {
    val tmp = Files.createTempFile("asciiart-", ".png")

    val bi = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB)
    bi.setRGB(0, 0, new Color(0, 0, 0).getRGB) // black
    ImageIO.write(bi, "png", tmp.toFile)

    val baos = new ByteArrayOutputStream()
    val out = new PrintStream(baos)

    val importerResolver = new ImporterResolver(
      Vector(path => new PngImageImporter(path))
    )

    val pipeline = new AsciiPipeline(new RgbToGreyConverter)
    val outputService = new OutputService(out)

    val app = new AsciiArtApp(importerResolver, pipeline, outputService)

    val plan = Plan(
      source = ImageSource.File(tmp),
      table = BourkeAsciiTable,
      greyFilters = Vector.empty,
      asciiFilters = Vector.empty,
      outputs = Vector(OutputTarget.Console)
    )

    app.run(plan).fold(err => fail(err.message), _ => ())

    val printed = baos.toString(StandardCharsets.UTF_8)
    val expectedChar = BourkeAsciiTable.charForValue(0).toString
    assert(printed == expectedChar)
  }

  test("AsciiArtApp writes ASCII to file") {
    val imgPath = Files.createTempFile("asciiart-", ".png")
    val outPath = Files.createTempFile("asciiart-out-", ".txt")

    val bi = new BufferedImage(2, 1, BufferedImage.TYPE_INT_RGB)
    bi.setRGB(0, 0, new Color(0, 0, 0).getRGB)
    bi.setRGB(1, 0, new Color(255, 255, 255).getRGB)
    ImageIO.write(bi, "png", imgPath.toFile)

    val importerResolver = new ImporterResolver(
      Vector(path => new PngImageImporter(path))
    )

    val pipeline = new AsciiPipeline(new RgbToGreyConverter)
    val outputService = new OutputService(System.out)

    val app = new AsciiArtApp(importerResolver, pipeline, outputService)

    val plan = Plan(
      source = ImageSource.File(imgPath),
      table = BourkeAsciiTable,
      greyFilters = Vector.empty,
      asciiFilters = Vector.empty,
      outputs = Vector(OutputTarget.File(outPath))
    )

    app.run(plan).fold(err => fail(err.message), _ => ())

    val content = Files.readString(outPath)
    assert(content.nonEmpty)
  }

  test("AsciiArtApp returns error when import fails") {
    val baos = new ByteArrayOutputStream()
    val out = new PrintStream(baos)

    val importerResolver =
      new ImporterResolver(Vector(path => new PngImageImporter(path)))
    val pipeline = new AsciiPipeline(new RgbToGreyConverter)
    val outputService = new OutputService(out)
    val app = new AsciiArtApp(importerResolver, pipeline, outputService)

    val plan = Plan(
      source = ImageSource.File(java.nio.file.Paths.get("does-not-exist.png")),
      table = BourkeAsciiTable,
      greyFilters = Vector.empty,
      asciiFilters = Vector.empty,
      outputs = Vector(OutputTarget.Console)
    )

    val res = app.run(plan)
    assert(res.isLeft)
    assert(baos.toString(StandardCharsets.UTF_8).isEmpty)
  }

  test("AsciiArtApp returns error when export fails") {
    val imgPath = Files.createTempFile("asciiart-", ".png")
    val outDir = Files.createTempDirectory("asciiart-out-") // adresář

    val bi = new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB)
    bi.setRGB(0, 0, new Color(0, 0, 0).getRGB)
    ImageIO.write(bi, "png", imgPath.toFile)

    val importerResolver =
      new ImporterResolver(Vector(path => new PngImageImporter(path)))
    val pipeline = new AsciiPipeline(new RgbToGreyConverter)
    val outputService = new OutputService(System.out)
    val app = new AsciiArtApp(importerResolver, pipeline, outputService)

    val plan = Plan(
      source = ImageSource.File(imgPath),
      table = BourkeAsciiTable,
      greyFilters = Vector.empty,
      asciiFilters = Vector.empty,
      outputs = Vector(OutputTarget.File(outDir))
    )

    val res = app.run(plan)
    assert(res.isLeft)
  }
}
