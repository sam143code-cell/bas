package io.bas.integration.impl.injectors.ovh;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.bas.authorisation.HttpClientFactory;
import io.bas.database.model.CatalogConnector;
import io.bas.database.model.ConnectorInstance;
import io.bas.database.model.ConnectorType;
import io.bas.executors.InjectorContext;
import io.bas.injectors.ovh.OvhSmsContract;
import io.bas.injectors.ovh.config.OvhSmsInjectorConfig;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.Integration;
import io.bas.integration.IntegrationFactory;
import io.bas.integration.configuration.BaseIntegrationConfigurationBuilder;
import io.bas.integration.migration.OvhInjectorConfigurationMigration;
import io.bas.service.FileService;
import io.bas.service.InjectExpectationService;
import io.bas.service.InjectorService;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("!test")
public class OvhInjectorIntegrationFactory extends IntegrationFactory {

  private final OvhSmsContract ovhSmsContract;
  private final InjectorContext injectorContext;
  private final OvhInjectorConfigurationMigration ovhInjectorConfigurationMigration;

  private final CatalogConnectorService catalogConnectorService;
  private final ConnectorInstanceService connectorInstanceService;
  private final InjectorService injectorService;
  private final InjectExpectationService injectExpectationService;
  private final FileService fileService;
  private final BaseIntegrationConfigurationBuilder baseIntegrationConfigurationBuilder;

  private final ComponentRequestEngine componentRequestEngine;

  public OvhInjectorIntegrationFactory(
      ConnectorInstanceService connectorInstanceService,
      CatalogConnectorService catalogConnectorService,
      ComponentRequestEngine componentRequestEngine,
      OvhSmsContract ovhSmsContract,
      InjectorContext injectorContext,
      OvhInjectorConfigurationMigration ovhInjectorConfigurationMigration,
      InjectorService injectorService,
      InjectExpectationService injectExpectationService,
      FileService fileService,
      BaseIntegrationConfigurationBuilder baseIntegrationConfigurationBuilder,
      HttpClientFactory httpClientFactory) {
    super(connectorInstanceService, catalogConnectorService, httpClientFactory);
    this.connectorInstanceService = connectorInstanceService;
    this.componentRequestEngine = componentRequestEngine;
    this.ovhSmsContract = ovhSmsContract;
    this.injectorContext = injectorContext;
    this.ovhInjectorConfigurationMigration = ovhInjectorConfigurationMigration;
    this.injectorService = injectorService;
    this.injectExpectationService = injectExpectationService;
    this.catalogConnectorService = catalogConnectorService;
    this.fileService = fileService;
    this.baseIntegrationConfigurationBuilder = baseIntegrationConfigurationBuilder;
  }

  @Override
  protected final String getClassName() {
    return this.getClass().getCanonicalName();
  }

  @Override
  protected void runMigrations() throws Exception {
    ovhInjectorConfigurationMigration.migrate();
  }

  @Override
  protected void insertCatalogEntry() throws Exception {
    CatalogConnector connector = new CatalogConnector();
    String logoFilename = "%s-logo.png".formatted(ovhSmsContract.getType());
    fileService.uploadStream(
        FileService.CONNECTORS_LOGO_PATH,
        logoFilename,
        getClass().getResourceAsStream("/img/icon-ovh-sms.png"));
    connector.setTitle("OVHCloud SMS Platform");
    connector.setSlug(ovhSmsContract.getType());
    connector.setLogoUrl(logoFilename);
    connector.setDescription(
        """
                    The OVHCloud SMS Platform injector is a built-in injector, meaning it is natively included in the platform.

                    It allows you to send SMS through the OVHCloud SMS services directly in your BAS simulations.
                """);
    connector.setShortDescription("Allow BAS to send SMS for table top exercises.");
    connector.setClassName(getClassName());
    connector.setContainerType(ConnectorType.INJECTOR);
    connector.setCatalogConnectorConfigurations(
        new OvhSmsInjectorConfig().toCatalogConfigurationSet(connector));
    catalogConnectorService.saveAll(List.of(connector));
  }

  @Override
  public Integration spawn(ConnectorInstance instance)
      throws JsonProcessingException,
          InvocationTargetException,
          NoSuchMethodException,
          InstantiationException,
          IllegalAccessException {
    return new OvhInjectorIntegration(
        componentRequestEngine,
        instance,
        connectorInstanceService,
        ovhSmsContract,
        injectorContext,
        injectorService,
        injectExpectationService,
        baseIntegrationConfigurationBuilder);
  }
}
