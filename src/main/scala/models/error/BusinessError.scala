package models.error

sealed trait BusinessError {
  def message: String
}

object BusinessError {

  final case class UnsupportedImageFormat(ext: String) extends BusinessError {
    override def message: String = s"Unsupported image format: $ext"
  }

  final case class MissingFileExtension(path: String) extends BusinessError {
    override def message: String = s"Missing file extension: $path"
  }

  final case class ImportFailed(reason: String) extends BusinessError {
    override def message: String = s"Import failed: $reason"
  }

  final case class ExportFailed(reason: String) extends BusinessError {
    override def message: String = s"Export failed: $reason"
  }

  final case class InvalidArguments(reason: String) extends BusinessError {
    override def message: String = s"Invalid arguments: $reason"
  }
}
