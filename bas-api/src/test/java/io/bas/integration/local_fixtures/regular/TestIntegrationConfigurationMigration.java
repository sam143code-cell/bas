package io.bas.integration.local_fixtures.regular;

import io.bas.integration.migration.ConfigurationMigration;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class TestIntegrationConfigurationMigration extends ConfigurationMigration {
  protected TestIntegrationConfigurationMigration(
      TestIntegrationConfiguration configuration,
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      EncryptionFactory encryptionFactory) {
    super(
        configuration,
        TestIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
