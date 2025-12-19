package models.table

object LightAsciiTable
    extends NonLinearAsciiTable(
      Vector(30 -> '@', 80 -> '#', 130 -> '*', 255 -> ' ')
    )
