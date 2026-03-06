package io.bas.integration.migration;

import io.bas.executors.tanium.config.TaniumExecutorConfig;
import io.bas.integration.impl.executors.tanium.TaniumExecutorIntegrationFactory;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class TaniumExecutorConfigurationMigration extends ConfigurationMigration {
  public TaniumExecutorConfigurationMigration(
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      TaniumExecutorConfig config,
      EncryptionFactory encryptionFactory) {
    super(
        config,
        TaniumExecutorIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
