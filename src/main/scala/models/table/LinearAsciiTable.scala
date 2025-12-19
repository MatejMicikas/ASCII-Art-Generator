package models.table

class LinearAsciiTable(chars: Vector[Char]) extends AsciiTable {

  require(chars.nonEmpty, "Ascii table must contain at least one char")

  override def charForValue(value: Int): Char = {
    val clamped = value.max(0).min(255)
    val interval = 255.0 / (chars.length - 1)
    val index = (clamped / interval).round.toInt
    chars(index)
  }
}

object LinearAsciiTable:

  def fromString(str: String): LinearAsciiTable =
    new LinearAsciiTable(str.toVector)
