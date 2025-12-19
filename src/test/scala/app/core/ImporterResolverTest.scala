package app.core

import app.pipeline.ImageSource
import models.error.BusinessError
import models.error.BusinessError.{MissingFileExtension, UnsupportedImageFormat}
import models.image.{RgbImage, RgbPixel}
import modules.importers.image.ImageIoFileImporter
import org.scalatest.funsuite.AnyFunSuite

import java.nio.file.{Path, Paths}

class ImporterResolverTest extends AnyFunSuite {

  private def dummyImage: RgbImage =
    RgbImage.fromRows(Vector(Vector(RgbPixel(0, 0, 0))))

  final private class FakeImporter(
    p: Path,
    exts: Set[String],
    name: String
  ) extends ImageIoFileImporter(
        path = p,
        formatName = name,
        allowedExtensions = exts
      ) {

    override def load(): Either[BusinessError, RgbImage] = Right(dummyImage)
  }

  test("resolves correct importer by extension (.png)") {
    val resolver = new ImporterResolver(
      Vector(
        p => new FakeImporter(p, Set(".png"), "png"),
        p => new FakeImporter(p, Set(".jpg", ".jpeg"), "jpeg"),
        p => new FakeImporter(p, Set(".gif"), "gif")
      )
    )

    val path = Paths.get("image.png")
    val img =
      resolver
        .load(ImageSource.File(path))
        .fold(err => fail(err.message), identity)

    assert(img.pixelAt(0, 0) == RgbPixel(0, 0, 0))
  }

  test("returns UnsupportedImageFormat for unsupported extension") {
    val resolver = new ImporterResolver(
      Vector(p => new FakeImporter(p, Set(".png"), "png"))
    )

    val path = Paths.get("image.bmp")
    val res = resolver.load(ImageSource.File(path))

    res match
      case Left(UnsupportedImageFormat(ext)) =>
        assert(ext == ".bmp")
      case other =>
        fail(s"Expected UnsupportedImageFormat, got: $other")
  }

  test("returns MissingFileExtension when file has no extension") {
    val resolver = new ImporterResolver(
      Vector(p => new FakeImporter(p, Set(".png"), "png"))
    )

    val path = Paths.get("image")
    val res = resolver.load(ImageSource.File(path))

    res match
      case Left(MissingFileExtension(_)) => succeed
      case other => fail(s"Expected MissingFileExtension, got: $other")
  }
}
