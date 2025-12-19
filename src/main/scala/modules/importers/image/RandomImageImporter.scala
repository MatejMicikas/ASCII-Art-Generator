package modules.importers.image

import models.error.BusinessError
import models.image.{RgbImage, RgbPixel}

import scala.util.Random

final class RandomImageImporter(val seed: Option[Long]) extends ImageImporter:

  override def load(): Either[BusinessError, RgbImage] = {
    val actualSeed = seed.getOrElse(System.nanoTime())
    val rnd = new Random(actualSeed)
    val width = rnd.between(50, 200)
    val height = rnd.between(50, 200)

    val rows =
      Vector.tabulate(height, width) { (_, _) =>
        RgbPixel(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256))
      }

    Right(RgbImage.fromRows(rows))
  }
