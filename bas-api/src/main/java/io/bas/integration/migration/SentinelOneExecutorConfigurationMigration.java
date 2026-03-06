package io.bas.integration.migration;

import io.bas.executors.sentinelone.config.SentinelOneExecutorConfig;
import io.bas.integration.impl.executors.sentinelone.SentinelOneExecutorIntegrationFactory;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class SentinelOneExecutorConfigurationMigration extends ConfigurationMigration {
  public SentinelOneExecutorConfigurationMigration(
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      SentinelOneExecutorConfig config,
      EncryptionFactory encryptionFactory) {
    super(
        config,
        SentinelOneExecutorIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
