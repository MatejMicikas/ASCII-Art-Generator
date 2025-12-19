package app.ui.parsing

import app.pipeline.{ImageSource, OutputTarget, Plan}
import models.error.BusinessError
import models.error.BusinessError.InvalidArguments
import models.image.{AsciiImage, GreyImage}
import models.table.{AsciiTable, BourkeAsciiTable, LightAsciiTable, LinearAsciiTable}
import modules.filters.Filter
import modules.filters.ascii.*
import modules.filters.grey.{GreyAspectRatio, GreyBrightness, GreyInvert}

import java.nio.file.Paths
import scala.annotation.tailrec
import scala.util.Try

object ArgParser:

  sealed trait ParseResult
  case object HelpRequested extends ParseResult
  final case class Parsed(plan: Plan) extends ParseResult
  final case class ParseError(err: BusinessError) extends ParseResult

  def parse(args: Array[String]): ParseResult =
    parseTokens(args.toList)

  private def parseTokens(tokens: List[String]): ParseResult =
    loop(tokens, ParserState())

  final case class ParserState(
    sourceOpt: Option[ImageSource] = None,
    seedOpt: Option[Long] = None,
    table: AsciiTable = BourkeAsciiTable,
    tableExplicitlySet: Boolean = false,
    greyFilters: Vector[Filter[GreyImage]] = Vector.empty,
    asciiFilters: Vector[Filter[AsciiImage]] = Vector.empty,
    outputs: Vector[OutputTarget] = Vector.empty
  ):
    def normalizeRandomSeed: ParserState =
      sourceOpt match
        case Some(ImageSource.Random(_)) =>
          copy(sourceOpt = Some(ImageSource.Random(seedOpt)))
        case _ => this

  @tailrec
  private def loop(
    tokens: List[String],
    st: ParserState
  ): ParseResult =
    tokens match
      case Nil =>
        val s = st.normalizeRandomSeed
        s.sourceOpt match
          case None =>
            ParseError(
              InvalidArguments(
                "Missing input image. Use --image PATH or --image-random"
              )
            )
          case Some(src) =>
            if s.outputs.isEmpty then
              ParseError(
                InvalidArguments(
                  "Missing output. Use --output-console and/or --output-file PATH"
                )
              )
            else
              Parsed(
                Plan(
                  source = src,
                  table = s.table,
                  greyFilters = s.greyFilters,
                  asciiFilters = s.asciiFilters,
                  outputs = s.outputs
                )
              )

      case "--help" :: _ =>
        HelpRequested

      // ---- INPUT ----
      case "--image" :: rest =>
        requireNext("--image", rest) match
          case Left(err)            => ParseError(err)
          case Right(pathStr, tail) =>
            if st.sourceOpt.nonEmpty then
              ParseError(
                InvalidArguments(
                  "Only one --image* argument can be specified (use either --image or --image-random)."
                )
              )
            else
              val next =
                st.copy(sourceOpt = Some(ImageSource.File(Paths.get(pathStr))))
              loop(tail, next)

      case "--image-random" :: tail =>
        if st.sourceOpt.nonEmpty then
          ParseError(
            InvalidArguments(
              "Only one --image* argument can be specified (use either --image or --image-random)."
            )
          )
        else {
          val next = st.copy(sourceOpt = Some(ImageSource.Random(st.seedOpt)))
          loop(tail, next)
        }

      case "--seed" :: rest =>
        requireNext("--seed", rest) match
          case Left(err)            => ParseError(err)
          case Right(seedStr, tail) =>
            parseLong(seedStr, "seed") match
              case Left(err)   => ParseError(err)
              case Right(seed) =>
                val next = st.copy(seedOpt = Some(seed)).normalizeRandomSeed
                loop(tail, next)

      // ---- TABLE ----
      case "--table" :: rest =>
        if st.tableExplicitlySet then
          ParseError(
            InvalidArguments(
              "Only one table can be specified. Use either --table or --custom-table (exactly once)."
            )
          )
        else
          requireNext("--table", rest) match
            case Left(err)         => ParseError(err)
            case Right(name, tail) =>
              resolveTable(name) match
                case Left(err) => ParseError(err)
                case Right(t)  =>
                  loop(tail, st.copy(table = t, tableExplicitlySet = true))

      case "--custom-table" :: rest =>
        if st.tableExplicitlySet then
          ParseError(
            InvalidArguments(
              "Only one table can be specified. Use either --table or --custom-table (exactly once)."
            )
          )
        else
          requireNext("--custom-table", rest) match
            case Left(err)          => ParseError(err)
            case Right(chars, tail) =>
              loop(
                tail,
                st.copy(
                  table = LinearAsciiTable.fromString(chars),
                  tableExplicitlySet = true
                )
              )

      // ---- GREY FILTERS ----
      case "--invert" :: tail =>
        loop(tail, st.copy(greyFilters = st.greyFilters :+ GreyInvert()))

      case "--brightness" :: rest =>
        requireNext("--brightness", rest) match
          case Left(err)      => ParseError(err)
          case Right(v, tail) =>
            parseInt(v, "brightness") match
              case Left(err) => ParseError(err)
              case Right(n)  =>
                val next =
                  st.copy(greyFilters = st.greyFilters :+ GreyBrightness(n))
                loop(tail, next)

      // ---- ASCII FILTERS ----
      case "--rotate" :: rest =>
        requireNext("--rotate", rest) match
          case Left(err)           => ParseError(err)
          case Right(degStr, tail) =>
            parseInt(degStr, "rotation degrees") match
              case Left(err)  => ParseError(err)
              case Right(deg) =>
                resolveRotateFilter(deg) match
                  case Left(err)      => ParseError(err)
                  case Right(None)    => loop(tail, st)
                  case Right(Some(f)) =>
                    val next = st.copy(asciiFilters = st.asciiFilters :+ f)
                    loop(tail, next)

      case "--scale" :: rest =>
        requireNext("--scale", rest) match
          case Left(err)      => ParseError(err)
          case Right(s, tail) =>
            parseDouble(s, "scale") match
              case Left(err) => ParseError(err)
              case Right(d)  =>
                resolveScaleFilter(d) match
                  case Left(err) => ParseError(err)
                  case Right(f)  =>
                    val next = st.copy(asciiFilters = st.asciiFilters :+ f)
                    loop(tail, next)

      case "--flip" :: rest =>
        requireNext("--flip", rest) match
          case Left(err)         => ParseError(err)
          case Right(axis, tail) =>
            axis.toLowerCase match
              case "x" =>
                loop(tail, st.copy(asciiFilters = st.asciiFilters :+ FlipX()))
              case "y" =>
                loop(tail, st.copy(asciiFilters = st.asciiFilters :+ FlipY()))
              case _ =>
                ParseError(
                  InvalidArguments(s"Flip axis must be x or y, got: '$axis'")
                )

      case "--font-aspect-ratio" :: rest =>
        requireNext("--font-aspect-ratio", rest) match
          case Left(err)          => ParseError(err)
          case Right(ratio, tail) =>
            parseAspect(ratio) match
              case Left(err)   => ParseError(err)
              case Right(x, y) =>
                val next =
                  st.copy(greyFilters = st.greyFilters :+ GreyAspectRatio(x, y))
                loop(tail, next)

      // ---- OUTPUTS ----
      case "--output-console" :: tail =>
        loop(tail, st.copy(outputs = st.outputs :+ OutputTarget.Console))

      case "--output-file" :: rest =>
        requireNext("--output-file", rest) match
          case Left(err)            => ParseError(err)
          case Right(pathStr, tail) =>
            val next = st.copy(outputs =
              st.outputs :+ OutputTarget.File(Paths.get(pathStr))
            )
            loop(tail, next)

      case other :: _ =>
        ParseError(InvalidArguments(s"Unknown option: $other"))

  private def requireNext(
    flag: String,
    rest: List[String]
  ): Either[BusinessError, (String, List[String])] =
    rest match
      case v :: tail => Right((v, tail))
      case Nil       =>
        Left(InvalidArguments(s"Missing value after $flag"))

  private def parseInt(s: String, what: String): Either[BusinessError, Int] =
    Try(s.toInt).toEither.left.map(_ =>
      InvalidArguments(s"Invalid $what: '$s'")
    )

  private def parseLong(s: String, what: String): Either[BusinessError, Long] =
    Try(s.toLong).toEither.left.map(_ =>
      InvalidArguments(s"Invalid $what: '$s'")
    )

  private def parseDouble(
    s: String,
    what: String
  ): Either[BusinessError, Double] =
    Try(s.toDouble).toEither.left.map(_ =>
      InvalidArguments(s"Invalid $what: '$s'")
    )

  private def parseAspect(s: String): Either[BusinessError, (Int, Int)] =
    s.split(":").toList match
      case xStr :: yStr :: Nil =>
        (Try(xStr.toInt).toOption, Try(yStr.toInt).toOption) match
          case (Some(x), Some(y)) if x > 0 && y > 0 => Right((x, y))
          case _                                    =>
            Left(
              InvalidArguments(
                s"Invalid font aspect ratio '$s', expected x:y with positive ints, e.g. 1:2"
              )
            )
      case _ =>
        Left(
          InvalidArguments(
            s"Invalid font aspect ratio '$s', expected x:y, e.g. 1:2"
          )
        )

  private def resolveTable(name: String): Either[BusinessError, AsciiTable] =
    name.toLowerCase match
      case "bourke" => Right(BourkeAsciiTable)
      case "light"  => Right(LightAsciiTable)
      case other    => Left(InvalidArguments(s"Unknown table: '$other'"))

  private def resolveRotateFilter(
    degrees: Int
  ): Either[BusinessError, Option[Filter[AsciiImage]]] = {
    val norm = ((degrees % 360) + 360) % 360

    norm match
      case 0   => Right(None)
      case 90  => Right(Some(Rotate90()))
      case 180 => Right(Some(Rotate180()))
      case 270 => Right(Some(Rotate270()))
      case _   =>
        Left(
          InvalidArguments(
            s"Rotate supports only multiples of 90. Got: $degrees"
          )
        )
  }

  private def resolveScaleFilter(
    factor: Double
  ): Either[BusinessError, Filter[AsciiImage]] =
    factor match {
      case 0.1  => Right(Scale01())
      case 0.25 => Right(Scale025())
      case 1    => Right(Scale1())
      case 4    => Right(Scale4())
      case _    =>
        Left(InvalidArguments(s"Scale supports 0.1, 0.25, 1, 4. Got: $factor"))
    }
