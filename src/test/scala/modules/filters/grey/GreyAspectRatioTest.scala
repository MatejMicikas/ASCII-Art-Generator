package modules.filters.grey

import models.image.{GreyImage, GreyPixel}
import org.scalatest.funsuite.AnyFunSuite

class GreyAspectRatioTest extends AnyFunSuite {

  private def grey(rows: Vector[Vector[Int]]): GreyImage =
    GreyImage.fromRows(
      rows.map(_.map(GreyPixel.apply))
    )

  test("GreyAspectRatio keeps height when fontX == fontY") {
    val img = grey(
      Vector(
        Vector(10, 20),
        Vector(30, 40)
      )
    )

    val filter = new GreyAspectRatio(fontX = 1, fontY = 1)
    val out = filter.apply(img)

    assert(out.size.width == img.size.width)
    assert(out.size.height == img.size.height)

    assert(out.pixelAt(0, 0) == GreyPixel(10))
    assert(out.pixelAt(1, 0) == GreyPixel(20))
    assert(out.pixelAt(0, 1) == GreyPixel(30))
    assert(out.pixelAt(1, 1) == GreyPixel(40))
  }

  test("GreyAspectRatio increases height when fontX > fontY") {
    val img = grey(
      Vector(
        Vector(10, 20),
        Vector(30, 40)
      )
    )

    val filter = new GreyAspectRatio(fontX = 2, fontY = 1)
    val out = filter.apply(img)

    assert(out.size.width == img.size.width)
    assert(out.size.height >= 3)

    val topRow =
      Vector(out.pixelAt(0, 0).intensity, out.pixelAt(1, 0).intensity)
    val bottomRow = Vector(
      out.pixelAt(0, out.size.height - 1).intensity,
      out.pixelAt(1, out.size.height - 1).intensity
    )

    assert(topRow == Vector(10, 20))
    assert(bottomRow == Vector(30, 40))
  }

  test("GreyAspectRatio decreases height when fontX < fontY") {
    val img = grey(
      Vector(
        Vector(10, 20),
        Vector(30, 40),
        Vector(50, 60),
        Vector(70, 80)
      )
    )

    val filter = new GreyAspectRatio(fontX = 1, fontY = 2)
    val out = filter.apply(img)

    assert(out.size.width == img.size.width)
    assert(out.size.height <= img.size.height)
    assert(out.size.height >= 1)

    val topRow =
      Vector(out.pixelAt(0, 0).intensity, out.pixelAt(1, 0).intensity)
    val bottomRow = Vector(
      out.pixelAt(0, out.size.height - 1).intensity,
      out.pixelAt(1, out.size.height - 1).intensity
    )

    assert(
      topRow == Vector(10, 20)
    )
    assert(
      bottomRow == Vector(70, 80)
    )
  }
}
