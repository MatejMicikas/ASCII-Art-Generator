package modules.importers.image

import java.nio.file.Path

class JpegImageImporter(path: Path)
    extends ImageIoFileImporter(path, "JPEG", Set(".jpg", ".jpeg"))
