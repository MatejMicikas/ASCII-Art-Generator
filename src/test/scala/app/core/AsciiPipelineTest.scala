package app.core

import app.pipeline.{ImageSource, OutputTarget, Plan}
import models.image.*
import models.table.BourkeAsciiTable
import modules.converters.RgbToGreyConverter
import modules.filters.Filter
import org.scalatest.funsuite.AnyFunSuite

import java.nio.file.Paths

class AsciiPipelineTest extends AnyFunSuite {

  private val rgbToGrey = new RgbToGreyConverter
  private val pipeline = new AsciiPipeline(rgbToGrey)

  private def plan(
    greyFilters: Vector[Filter[GreyImage]] = Vector.empty,
    asciiFilters: Vector[Filter[AsciiImage]] = Vector.empty
  ): Plan =
    Plan(
      source = ImageSource.File(Paths.get("dummy.png")),
      table = BourkeAsciiTable,
      greyFilters = greyFilters,
      asciiFilters = asciiFilters,
      outputs = Vector(OutputTarget.Console)
    )

  test("pipeline converts RGB -> ASCII deterministically (no filters)") {
    val rgb = RgbImage.fromRows(Vector(Vector(RgbPixel(0, 0, 0)))) // black
    val out = pipeline.run(rgb, plan())

    val expectedChar = BourkeAsciiTable.charForValue(0)
    assert(out.size.width == 1)
    assert(out.size.height == 1)
    assert(out.charAt(0, 0) == expectedChar)
  }

  test("applies grey filters before ASCII conversion") {
    val toWhiteGrey = new Filter[GreyImage] {
      override def apply(img: GreyImage): GreyImage = {
        val rows = Vector
          .tabulate(img.size.height, img.size.width) { (_, _) =>
            GreyPixel(255)
          }
          .map(_.toVector)
        GreyImage.fromRows(rows)
      }
    }

    val rgb =
      RgbImage.fromRows(Vector(Vector(RgbPixel(0, 0, 0))))
    val out = pipeline.run(rgb, plan(greyFilters = Vector(toWhiteGrey)))

    val expectedChar = BourkeAsciiTable.charForValue(255)
    assert(out.charAt(0, 0) == expectedChar)
  }

  test("applies ascii filters after ASCII conversion") {
    val filter = new Filter[AsciiImage] {
      override def apply(img: AsciiImage): AsciiImage = {
        val lines = Vector.fill(img.size.height)("#" * img.size.width)
        AsciiImage.fromLines(lines)
      }
    }

    val rgb = RgbImage.fromRows(Vector(Vector(RgbPixel(0, 0, 0))))
    val out = pipeline.run(rgb, plan(asciiFilters = Vector(filter)))

    assert(out.charAt(0, 0) == '#')
  }

  test("filters are applied in order") {
    val f1 = new Filter[AsciiImage] {
      override def apply(img: AsciiImage): AsciiImage =
        AsciiImage.fromLines(Vector.fill(img.size.height)("A" * img.size.width))
    }
    val f2 = new Filter[AsciiImage] {
      override def apply(img: AsciiImage): AsciiImage =
        AsciiImage.fromLines(Vector.fill(img.size.height)("B" * img.size.width))
    }

    val rgb = RgbImage.fromRows(Vector(Vector(RgbPixel(0, 0, 0))))
    val out = pipeline.run(rgb, plan(asciiFilters = Vector(f1, f2)))

    assert(out.charAt(0, 0) == 'B')
  }
}
