package modules.importers.image

import org.scalatest.funsuite.AnyFunSuite

import java.awt.Color
import java.awt.image.BufferedImage
import java.nio.file.Files
import javax.imageio.ImageIO

class JpegImageImporterTest extends AnyFunSuite {

  test("JpegImageImporter loads jpeg and preserves size") {
    val tmp = Files.createTempFile("asciiart-", ".jpg")

    val bi = new BufferedImage(2, 1, BufferedImage.TYPE_INT_RGB)
    bi.setRGB(0, 0, new Color(255, 0, 0).getRGB) // red
    bi.setRGB(1, 0, new Color(0, 255, 0).getRGB) // green
    ImageIO.write(bi, "jpg", tmp.toFile)

    val res = new JpegImageImporter(tmp).load()
    val loaded = res.fold(err => fail(err.message), img => img)

    assert(loaded.size.width == 2)
    assert(loaded.size.height == 1)
  }
}
