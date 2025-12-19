package Main

import app.core.{AsciiArtApp, AsciiPipeline, ImporterResolver, OutputService}
import app.rendering.{ConsoleViewRenderer, IViewRenderer}
import app.ui.parsing.ArgParser
import app.views.{ErrorView, HelpView}
import modules.converters.RgbToGreyConverter
import modules.importers.image.{GifImageImporter, JpegImageImporter, PngImageImporter}

@main def main(args: String*): Unit =

  val renderer: IViewRenderer = new ConsoleViewRenderer

  ArgParser.parse(args.toArray) match {
    case ArgParser.HelpRequested =>
      renderer.renderView(HelpView())
      ()

    case ArgParser.ParseError(msg) =>
      renderer.renderView(ErrorView(msg.message))

    case ArgParser.Parsed(plan) =>
      val importerResolver = new ImporterResolver(
        Vector(
          path => new PngImageImporter(path),
          path => new JpegImageImporter(path),
          path => new GifImageImporter(path)
        )
      )

      val pipeline = new AsciiPipeline(new RgbToGreyConverter)
      val outputService = new OutputService(System.out)

      val app = new AsciiArtApp(importerResolver, pipeline, outputService)

      app.run(plan) match
        case Left(err) =>
          renderer.renderView(ErrorView(err.message))
        case Right(_) => ()
  }
