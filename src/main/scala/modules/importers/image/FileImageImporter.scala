package modules.importers.image

import java.nio.file.Path

trait FileImageImporter extends ImageImporter {

  def path: Path
}
