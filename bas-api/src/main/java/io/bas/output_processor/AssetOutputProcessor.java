package io.bas.output_processor;

import io.bas.database.model.ContractOutputTechnicalType;
import io.bas.database.model.ContractOutputType;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class AssetOutputProcessor extends AbstractOutputProcessor {

  public AssetOutputProcessor() {
    super(ContractOutputType.Asset, ContractOutputTechnicalType.Object, List.of(), false);
  }
}
