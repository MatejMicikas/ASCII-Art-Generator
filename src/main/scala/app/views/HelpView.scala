package app.views

class HelpView extends IView {

  override def render(): String =
    s"""|Usage (sbt):
        |  run [options]
        |
        |Mandatory options:
        |  Image source (choose exactly one):
        |    --image "path"              Load image from given path (jpg, png, gif)
        |    --image-random              Use randomly generated image (can be combined with --seed)
        |
        |  Output target (at least one required):
        |    --output-console            Print ASCII art to console
        |    --output-file "path"        Save ASCII art to a text file
        |
        |Optional options:
        |  --table name                  Use predefined ASCII table (e.g. "bourke")
        |  --custom-table chars          Use custom linear table from characters (e.g. ".:-=+*#%@")
        |  --rotate degrees              Rotate ASCII image (supported: multiples of 90)
        |  --scale value                 Scale ASCII image (supported: 0.25, 1, 4)
        |  --invert                      Invert brightness (on greyscale image)
        |  --flip x|y                    Flip ASCII image horizontally (x) or vertically (y)
        |  --brightness value            Adjust brightness on greyscale image (integer, can be negative)
        |  --font-aspect-ratio x:y       Adjust ASCII art for font aspect ratio (e.g. 1:2)
        |  --seed value                  Set seed for random image generator (Long, for reproducible output)
        |  --help                        Show this help and exit
        |
        |Examples:
        |  run --image "photo.jpg" --scale 0.25 --output-console
        |  run --image-random --seed 42 --invert --output-file "out.txt"
        |  run --image "pic.png" --rotate 90 --flip x --output-console --output-file "out.txt"
        |""".stripMargin
}
