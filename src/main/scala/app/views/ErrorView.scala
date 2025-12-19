package app.views

class ErrorView(message: String) extends IView {

  override def render(): String =
    s"""|ERROR: $message
    |Tip: run with --help
    |""".stripMargin
}
