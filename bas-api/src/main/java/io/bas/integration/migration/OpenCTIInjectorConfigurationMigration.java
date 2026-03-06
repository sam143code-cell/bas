package io.bas.integration.migration;

import io.bas.injectors.opencti.config.OpenCTIInjectorConfig;
import io.bas.integration.impl.injectors.opencti.OpenCTIInjectorIntegrationFactory;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import org.springframework.stereotype.Component;

@Component
public class OpenCTIInjectorConfigurationMigration extends ConfigurationMigration {
  public OpenCTIInjectorConfigurationMigration(
      CatalogConnectorService catalogConnectorService,
      ConnectorInstanceService connectorInstanceService,
      OpenCTIInjectorConfig config,
      EncryptionFactory encryptionFactory) {
    super(
        config,
        OpenCTIInjectorIntegrationFactory.class.getCanonicalName(),
        catalogConnectorService,
        connectorInstanceService,
        encryptionFactory);
  }
}
