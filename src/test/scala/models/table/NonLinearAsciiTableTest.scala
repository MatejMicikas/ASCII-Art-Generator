package models.table

import org.scalatest.funsuite.AnyFunSuite

class NonLinearAsciiTableTest extends AnyFunSuite {

  private val table = new NonLinearAsciiTable(
    Vector(
      100 -> 'A',
      200 -> 'B',
      255 -> 'C'
    )
  )

  test("charForValue picks correct range") {
    // <= 100 -> 'A'
    assert(table.charForValue(0) == 'A')
    assert(table.charForValue(50) == 'A')
    assert(table.charForValue(100) == 'A')

    // 101 to 200 -> 'B'
    assert(table.charForValue(101) == 'B')
    assert(table.charForValue(150) == 'B')
    assert(table.charForValue(200) == 'B')

    // > 200 -> 'C'
    assert(table.charForValue(201) == 'C')
    assert(table.charForValue(255) == 'C')
  }

  test("charForValue clamps below 0 and above 255") {
    assert(table.charForValue(-10) == 'A') // clamped to 0
    assert(table.charForValue(300) == 'C') // clamped to 255
  }

  test("constructor fails when ranges are empty") {
    intercept[IllegalArgumentException] {
      new NonLinearAsciiTable(Vector.empty)
    }
  }

  test("constructor fails when first threshold is not >= 0") {
    intercept[IllegalArgumentException] {
      new NonLinearAsciiTable(Vector(-1 -> 'A'))
    }
  }

  test("constructor fails when last range does not end at 255") {
    intercept[IllegalArgumentException] {
      new NonLinearAsciiTable(Vector(100 -> 'A'))
    }
  }

  test("constructor fails when thresholds are not strictly increasing") {
    intercept[IllegalArgumentException] {
      new NonLinearAsciiTable(
        Vector(
          100 -> 'A',
          100 -> 'B',
          255 -> 'C'
        )
      )
    }
  }
}
