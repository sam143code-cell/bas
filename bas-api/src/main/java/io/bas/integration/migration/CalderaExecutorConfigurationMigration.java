package io.bas.integration.migration;

import io.bas.executors.caldera.config.CalderaExecutorConfig;
import io.bas.integration.impl.executors.caldera.CalderaExecutorIntegrationFactory;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class CalderaExecutorConfigurationMigration extends ConfigurationMigration {
  protected CalderaExecutorConfigurationMigration(
      CalderaExecutorConfig configuration,
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      EncryptionFactory encryptionFactory) {
    super(
        configuration,
        CalderaExecutorIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
