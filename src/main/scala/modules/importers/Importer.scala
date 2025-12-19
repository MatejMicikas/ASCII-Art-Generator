package modules.importers

import models.error.BusinessError

trait Importer[+T]:
  def load(): Either[BusinessError, T]
