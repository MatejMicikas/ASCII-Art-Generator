package models.table

import org.scalatest.funsuite.AnyFunSuite

class PredefinedTablesTest extends AnyFunSuite {

  test("BourkeAsciiTable returns some character for full 0-255 range") {
    val chars = " .:-=+*#%@"

    for (v <- 0 to 255) {
      val ch = BourkeAsciiTable.charForValue(v)
      assert(chars.contains(ch))
    }
  }

  test(
    "LightAsciiTable maps values to expected chars based on configured ranges"
  ) {
    // <= 30 -> '@'
    assert(LightAsciiTable.charForValue(0) == '@')
    assert(LightAsciiTable.charForValue(15) == '@')
    assert(LightAsciiTable.charForValue(30) == '@')

    // 31 to 80 -> '#'
    assert(LightAsciiTable.charForValue(31) == '#')
    assert(LightAsciiTable.charForValue(50) == '#')
    assert(LightAsciiTable.charForValue(80) == '#')

    // 81 to 130 -> '*'
    assert(LightAsciiTable.charForValue(81) == '*')
    assert(LightAsciiTable.charForValue(100) == '*')
    assert(LightAsciiTable.charForValue(130) == '*')

    // 131 to 255 -> ' '
    assert(LightAsciiTable.charForValue(131) == ' ')
    assert(LightAsciiTable.charForValue(200) == ' ')
    assert(LightAsciiTable.charForValue(255) == ' ')

    // clamp below 0 and above 255
    assert(LightAsciiTable.charForValue(-10) == '@') // clamped to 0
    assert(LightAsciiTable.charForValue(300) == ' ') // clamped to 255
  }
}
