package io.bas.output_processor;

import com.fasterxml.jackson.databind.JsonNode;
import io.bas.database.model.ContractOutputTechnicalType;
import io.bas.database.model.ContractOutputType;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class NumberOutputProcessor extends AbstractOutputProcessor {

  public NumberOutputProcessor() {
    super(ContractOutputType.Number, ContractOutputTechnicalType.Number, List.of(), true);
  }

  @Override
  public String toFindingValue(JsonNode jsonNode) {
    return buildString(jsonNode);
  }
}
