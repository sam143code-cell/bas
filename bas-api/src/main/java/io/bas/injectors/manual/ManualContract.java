package io.bas.injectors.manual;

import static io.bas.helper.SupportedLanguage.en;
import static io.bas.helper.SupportedLanguage.fr;
import static io.bas.injector_contract.Contract.manualContract;
import static io.bas.injector_contract.ContractCardinality.Multiple;
import static io.bas.injector_contract.ContractDef.contractBuilder;
import static io.bas.injector_contract.fields.ContractExpectations.expectationsField;
import static io.bas.injector_contract.fields.ContractTeam.teamField;

import io.bas.database.model.Endpoint;
import io.bas.helper.SupportedLanguage;
import io.bas.injector_contract.Contract;
import io.bas.injector_contract.ContractConfig;
import io.bas.injector_contract.Contractor;
import io.bas.injector_contract.ContractorIcon;
import io.bas.injector_contract.fields.ContractElement;
import io.bas.rest.domain.enums.PresetDomain;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Component;

@Component
public class ManualContract extends Contractor {
  public static final String TYPE = "bas_manual";

  public static final String MANUAL_DEFAULT = "d02e9132-b9d0-4daa-b3b1-4b9871f8472c";

  private final List<Contract> contracts;

  private final ContractConfig config;

  public ManualContract() {

    ContractElement teams = teamField(Multiple);
    ContractElement expectations = expectationsField();

    Map<SupportedLanguage, String> label = Map.of(en, "Manual", fr, "Manuel");
    config = new ContractConfig(TYPE, label, "#009688", "#009688", "/img/manual.png");

    List<ContractElement> instance =
        contractBuilder().mandatoryOnCondition(teams, expectations).optional(expectations).build();
    contracts =
        List.of(
            manualContract(
                config,
                MANUAL_DEFAULT,
                Map.of(en, "Manual", fr, "Manuel"),
                instance,
                List.of(Endpoint.PLATFORM_TYPE.Internal),
                false,
                Set.of(PresetDomain.EMAIL_INFILTRATION, PresetDomain.TABLETOP)));
  }

  @Override
  public String getType() {
    return TYPE;
  }

  @Override
  public ContractConfig getConfig() {
    return config;
  }

  @Override
  public List<Contract> contracts() {
    return contracts;
  }

  @Override
  public ContractorIcon getIcon() {
    InputStream iconStream = getClass().getResourceAsStream("/img/icon-manual.png");
    return new ContractorIcon(iconStream);
  }
}
