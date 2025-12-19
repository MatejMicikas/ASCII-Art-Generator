package app.pipeline

import java.nio.file.Path

sealed trait OutputTarget
object OutputTarget:
  case object Console extends OutputTarget
  final case class File(path: Path) extends OutputTarget
