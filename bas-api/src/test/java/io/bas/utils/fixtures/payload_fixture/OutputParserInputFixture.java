package io.bas.utils.fixtures.payload_fixture;

import io.bas.database.model.*;
import io.bas.rest.payload.output_parser.OutputParserInput;

public class OutputParserInputFixture {

  public static OutputParserInput createDefaultOutputParseInput() {
    OutputParserInput outputParserInput = new OutputParserInput();
    outputParserInput.setMode(ParserMode.STDOUT);
    outputParserInput.setType(ParserType.REGEX);
    return outputParserInput;
  }
}
