package io.bas.integration.migration;

import io.bas.injectors.ovh.config.OvhSmsInjectorConfig;
import io.bas.integration.impl.injectors.ovh.OvhInjectorIntegrationFactory;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class OvhInjectorConfigurationMigration extends ConfigurationMigration {
  public OvhInjectorConfigurationMigration(
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      OvhSmsInjectorConfig config,
      EncryptionFactory encryptionFactory) {
    super(
        config,
        OvhInjectorIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
