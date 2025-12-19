package models.table

class NonLinearAsciiTable(ranges: Vector[(Int, Char)])
    extends AsciiTable {

  require(
    ranges.nonEmpty,
    "Non linear ascii table must contain at least one range"
  )
  require(ranges.last._1 == 255, "Last range must end at 255")
  require(ranges.head._1 >= 0, "First threshold must be >= 0")
  require(
    ranges.sliding(2).forall {
      case Vector((prevMax, _), (nextMax, _)) => nextMax > prevMax
      case _                                  => true
    },
    "Thresholds must be strictly increasing"
  )

  override def charForValue(value: Int): Char = {
    val clamped = value.max(0).min(255)
    ranges.find { case (maxVal, _) => clamped <= maxVal } match
      case Some((_, char)) => char
      case None            => ranges.last._2
  }
}
