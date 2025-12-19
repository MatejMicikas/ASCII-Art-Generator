package modules.importers.image

import org.scalatest.funsuite.AnyFunSuite

class RandomImageImporterTest extends AnyFunSuite {

  test("RandomImageImporter is deterministic with the same seed") {
    val seed = Some(12345L)

    val res1 = new RandomImageImporter(seed).load()
    val img1 = res1.fold(err => fail(err.message), img => img)

    val res2 = new RandomImageImporter(seed).load()
    val img2 = res2.fold(err => fail(err.message), img => img)

    assert(img1.size == img2.size)
    assert(img1.pixelAt(0, 0) == img2.pixelAt(0, 0))
    assert(
      img1.pixelAt(img1.size.width - 1, img1.size.height - 1) ==
        img2.pixelAt(img2.size.width - 1, img2.size.height - 1)
    )
  }

  test("RandomImageImporter generates size within expected bounds") {
    val res = new RandomImageImporter(Some(1L)).load()
    val img = res.fold(err => fail(err.message), img => img)

    assert(img.size.width >= 50 && img.size.width <= 200)
    assert(img.size.height >= 50 && img.size.height <= 200)
  }
}
