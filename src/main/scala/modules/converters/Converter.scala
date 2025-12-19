package modules.converters

trait Converter[-In, +Out]:
  def convert(rgbImage: In): Out
