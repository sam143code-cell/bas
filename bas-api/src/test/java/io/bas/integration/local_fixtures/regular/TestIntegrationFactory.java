package io.bas.integration.local_fixtures.regular;

import io.bas.authorisation.HttpClientFactory;
import io.bas.database.model.CatalogConnector;
import io.bas.database.model.ConnectorInstance;
import io.bas.database.model.ConnectorInstancePersisted;
import io.bas.database.model.ConnectorType;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.Integration;
import io.bas.integration.IntegrationFactory;
import io.bas.service.FileService;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import io.bas.service.connector_instances.EncryptionFactory;
import io.bas.service.connector_instances.EncryptionService;
import java.util.List;

public class TestIntegrationFactory extends IntegrationFactory {
  private final FileService fileService;
  private final CatalogConnectorService catalogConnectorService;
  private final TestIntegrationConfigurationMigration testIntegrationConfigurationMigration;
  private final ComponentRequestEngine componentRequestEngine;
  private final ConnectorInstanceService connectorInstanceService;
  private final EncryptionFactory encryptionFactory;

  public TestIntegrationFactory(
      ConnectorInstanceService connectorInstanceService,
      CatalogConnectorService catalogConnectorService,
      FileService fileService,
      TestIntegrationConfigurationMigration testIntegrationConfigurationMigration,
      ComponentRequestEngine componentRequestEngine,
      HttpClientFactory httpClientFactory,
      EncryptionFactory encryptionFactory) {
    super(connectorInstanceService, catalogConnectorService, httpClientFactory);
    this.fileService = fileService;
    this.catalogConnectorService = catalogConnectorService;
    this.testIntegrationConfigurationMigration = testIntegrationConfigurationMigration;
    this.componentRequestEngine = componentRequestEngine;
    this.connectorInstanceService = connectorInstanceService;
    this.encryptionFactory = encryptionFactory;
  }

  @Override
  protected final String getClassName() {
    return this.getClass().getCanonicalName();
  }

  @Override
  protected void runMigrations() throws Exception {
    testIntegrationConfigurationMigration.migrate();
  }

  @Override
  protected void insertCatalogEntry() throws Exception {
    String logoFilename = "%s-logo.png".formatted(getClassName());
    fileService.uploadStream(
        FileService.CONNECTORS_LOGO_PATH,
        logoFilename,
        getClass().getResourceAsStream("/img/icon-default.png"));
    CatalogConnector connector = new CatalogConnector();
    connector.setTitle("Test Integration");
    connector.setSlug(getClassName());
    connector.setLogoUrl(logoFilename);
    connector.setDescription("This is a test integration.");
    connector.setShortDescription("Test integration.");
    connector.setClassName(getClassName());
    connector.setSubscriptionLink("https://testintegration.example");
    connector.setContainerType(ConnectorType.EXECUTOR);
    connector.setCatalogConnectorConfigurations(
        new TestIntegrationConfiguration().toCatalogConfigurationSet(connector));
    catalogConnectorService.saveAll(List.of(connector));
  }

  @Override
  public Integration spawn(ConnectorInstance instance) {
    EncryptionService encryptionService = null;
    if (instance instanceof ConnectorInstancePersisted) {
      encryptionService =
          encryptionFactory.getEncryptionService(
              ((ConnectorInstancePersisted) instance).getCatalogConnector());
    }
    return new TestIntegration(
        componentRequestEngine, instance, connectorInstanceService, encryptionService);
  }
}
