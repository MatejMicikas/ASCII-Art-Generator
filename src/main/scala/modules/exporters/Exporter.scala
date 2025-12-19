package modules.exporters

import models.error.BusinessError

trait Exporter[-T]:
  def output(value: T): Either[BusinessError, Unit]
