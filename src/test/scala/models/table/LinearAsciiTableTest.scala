package models.table

import org.scalatest.funsuite.AnyFunSuite

class LinearAsciiTableTest extends AnyFunSuite {

  test("fromString creates table with all characters") {
    val table = LinearAsciiTable.fromString(".#")

    assert(table.charForValue(0) == '.')
    assert(table.charForValue(255) == '#')
  }

  test("charForValue clamps input between 0 and 255") {
    val table = LinearAsciiTable.fromString(".#")

    assert(table.charForValue(-10) == '.')
    assert(table.charForValue(0) == '.')
    assert(table.charForValue(127) == '.')
    assert(table.charForValue(300) == '#')
  }

  test("constructor fails for empty character set") {
    intercept[IllegalArgumentException] {
      new LinearAsciiTable(Vector.empty)
    }
  }
}
