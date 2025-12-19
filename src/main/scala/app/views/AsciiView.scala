package app.views

import models.image.AsciiImage

class AsciiView(img: AsciiImage) extends IView {

  override def render(): String = img.asString
  def lines: Seq[String] = img.asString.split("\n").toSeq
}
