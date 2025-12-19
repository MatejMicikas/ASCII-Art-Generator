package modules.importers.image

import models.error.BusinessError
import models.error.BusinessError.ImportFailed
import models.image.{RgbImage, RgbPixel}

import java.awt.Color
import java.awt.image.BufferedImage
import java.io.IOException
import java.nio.file.{Files, Path}
import javax.imageio.ImageIO

abstract class ImageIoFileImporter(
  val path: Path,
  val formatName: String,
  val allowedExtensions: Set[String]
) extends FileImageImporter:

  private def fileExtension(path: Path): String = {
    val name = path.getFileName.toString
    val idx = name.lastIndexOf(".")
    if idx < 0 then "" else name.substring(idx).toLowerCase
  }

  override def load(): Either[BusinessError, RgbImage] =
    if !Files.exists(path) then Left(ImportFailed(s"File not found $path"))
    else
      val ext = fileExtension(path)
      if !allowedExtensions.contains(ext) then
        Left(
          ImportFailed(s"Invalid file extension $ext for $formatName: $path")
        )
      else
        try {
          val maybeBufferedImage: Option[BufferedImage] = Option(
            ImageIO.read(path.toFile)
          )

          maybeBufferedImage match
            case None =>
              Left(
                ImportFailed(s"Unsupported or invalid $formatName file: $path")
              )

            case Some(bufferedImage) =>
              val width = bufferedImage.getWidth
              val height = bufferedImage.getHeight

              val rows: Vector[Vector[RgbPixel]] =
                Vector.tabulate(height, width) { (y, x) =>
                  val color = new Color(bufferedImage.getRGB(x, y))
                  RgbPixel(color.getRed, color.getGreen, color.getBlue)
                }

              Right(RgbImage.fromRows(rows))
        } catch
          case ex: IOException =>
            Left(
              ImportFailed(
                s"Failed to read $formatName file $path: ${ex.getMessage}"
              )
            )
