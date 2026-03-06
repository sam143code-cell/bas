package io.bas.injectors.bas;

import static io.bas.helper.SupportedLanguage.en;
import static io.bas.helper.SupportedLanguage.fr;

import io.bas.helper.SupportedLanguage;
import io.bas.injector_contract.Contract;
import io.bas.injector_contract.ContractConfig;
import io.bas.injector_contract.Contractor;
import io.bas.injector_contract.ContractorIcon;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BASImplantContract extends Contractor {

  public static final String TYPE = "bas_implant";

  @Override
  public String getType() {
    return TYPE;
  }

  public ContractorIcon getIcon() {
    InputStream iconStream = getClass().getResourceAsStream("/img/icon-bas.png");
    return new ContractorIcon(iconStream);
  }

  @Override
  public ContractConfig getConfig() {
    Map<SupportedLanguage, String> labels = Map.of(en, "BAS Implant", fr, "BAS Implant");
    return new ContractConfig(TYPE, labels, "#8b0000", "#8b0000", "/img/icon-bas.png");
  }

  @Override
  public List<Contract> contracts() throws Exception {
    return List.of();
  }
}
