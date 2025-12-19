package app.ui.parsing

import app.pipeline.{ImageSource, OutputTarget}
import models.error.BusinessError.InvalidArguments
import org.scalatest.funsuite.AnyFunSuite

import java.nio.file.Paths

class ArgParserTest extends AnyFunSuite {

  test("parse fails when no image source is provided") {
    val res = ArgParser.parse(Array("--output-console")) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse fails when no output is provided") {
    val res = ArgParser.parse(Array("--image", "img.png")) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse fails when both --image and --image-random are specified") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--image-random", "--output-console")
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse accepts when both --image + --output-console") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--output-console")
    )

    res match
      case ArgParser.Parsed(plan) =>
        assert(plan.source == ImageSource.File(Paths.get("img.png")))
        assert(plan.outputs.contains(OutputTarget.Console))
      case other => fail(s"Expected Parsed, got $other")
  }

  test("parse accepts --image-random with seed") {
    val res = ArgParser.parse(
      Array("--image-random", "--seed", "42", "--output-console")
    )

    res match
      case ArgParser.Parsed(plan) =>
        plan.source match
          case ImageSource.Random(seedOpt) => assert(seedOpt.contains(42L))
          case other => fail(s"Expected Random source, got $other")
      case other => fail(s"Expected Parsed, got $other")
  }

  test("parse fails on invalid rotate value") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--rotate", "45", "--output-console")
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse fails on invalid scale value") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--scale", "2", "--output-console")
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse fails on invalid flip axis") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--flip", "z", "--output-console")
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse fails on unknown table") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--table", "unknown", "--output-console")
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test("parse accepts custom table") {
    val res = ArgParser.parse(
      Array("--image", "img.png", "--custom-table", ".#", "--output-console")
    )

    res match
      case ArgParser.Parsed(plan) =>
        assert(plan.table.charForValue(0) == '.')
        assert(plan.table.charForValue(255) == '#')
      case other => fail(s"Expected Parsed, got $other")
  }

  test(
    "parse fails when both --table and --custom-table are specified (table first)"
  ) {
    val res = ArgParser.parse(
      Array(
        "--image",
        "img.png",
        "--table",
        "bourke",
        "--custom-table",
        ".#",
        "--output-console"
      )
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }

  test(
    "parse fails when both --custom-table and --table are specified (custom first)"
  ) {
    val res = ArgParser.parse(
      Array(
        "--image",
        "img.png",
        "--custom-table",
        ".#",
        "--table",
        "light",
        "--output-console"
      )
    ) match
      case ArgParser.ParseError(InvalidArguments(_)) => succeed
      case other => fail(s"Expected ParseError, got $other")
  }
}
