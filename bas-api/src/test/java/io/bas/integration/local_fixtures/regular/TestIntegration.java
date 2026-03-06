package io.bas.integration.local_fixtures.regular;

import io.bas.database.model.ConnectorInstance;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.Integration;
import io.bas.integration.QualifiedComponent;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionService;

public class TestIntegration extends Integration {
  public static final String TEST_COMPONENT_IDENTIFIER = "test_component_identifier";

  @QualifiedComponent(identifier = TEST_COMPONENT_IDENTIFIER)
  private TestIntegrationComponent testIntegrationComponent;

  public TestIntegration(
      ComponentRequestEngine componentRequestEngine,
      ConnectorInstance connectorInstance,
      ConnectorInstanceService connectorInstanceService,
      EncryptionService encryptionService) {
    super(componentRequestEngine, connectorInstance, connectorInstanceService);
  }

  @Override
  protected void innerStart() throws Exception {
    testIntegrationComponent = new TestIntegrationComponent();
  }

  @Override
  protected void refresh() throws Exception {
    // noop
  }

  @Override
  protected void innerStop() {
    // noop
  }
}
