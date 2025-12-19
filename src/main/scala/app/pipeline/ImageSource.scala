package app.pipeline

import java.nio.file.Path

sealed trait ImageSource
object ImageSource:
  final case class File(path: Path) extends ImageSource
  final case class Random(seed: Option[Long])
      extends ImageSource
