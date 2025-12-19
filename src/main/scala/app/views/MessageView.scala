package app.views

class MessageView(message: String) extends IView {

  override def render(): String = message
}
