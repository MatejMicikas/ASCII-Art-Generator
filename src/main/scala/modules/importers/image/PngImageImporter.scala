package modules.importers.image

import java.nio.file.Path

class PngImageImporter(path: Path)
    extends ImageIoFileImporter(path, "PNG", Set(".png"))
