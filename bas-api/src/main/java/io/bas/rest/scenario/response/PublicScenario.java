package io.bas.rest.scenario.response;

import io.bas.database.model.Scenario;
import io.bas.rest.challenge.output.PublicEntity;

public class PublicScenario extends PublicEntity {

  public PublicScenario(Scenario scenario) {
    setId(scenario.getId());
    setName(scenario.getName());
    setDescription(scenario.getDescription());
  }
}
