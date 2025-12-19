package app.rendering

import app.views.IView

trait IViewRenderer {

  def renderView(view: IView): Unit
}

class ConsoleViewRenderer extends IViewRenderer {

  override def renderView(view: IView): Unit = print(view.render())
}
