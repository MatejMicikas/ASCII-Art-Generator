package modules.importers.image

import java.nio.file.Path

class GifImageImporter(path: Path)
    extends ImageIoFileImporter(path, "GIF", Set(".gif"))
