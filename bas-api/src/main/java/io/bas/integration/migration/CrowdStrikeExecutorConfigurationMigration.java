package io.bas.integration.migration;

import io.bas.executors.crowdstrike.config.CrowdStrikeExecutorConfig;
import io.bas.integration.impl.executors.crowdstrike.CrowdStrikeExecutorIntegrationFactory;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class CrowdStrikeExecutorConfigurationMigration extends ConfigurationMigration {
  public CrowdStrikeExecutorConfigurationMigration(
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      CrowdStrikeExecutorConfig config,
      EncryptionFactory encryptionFactory) {
    super(
        config,
        CrowdStrikeExecutorIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
