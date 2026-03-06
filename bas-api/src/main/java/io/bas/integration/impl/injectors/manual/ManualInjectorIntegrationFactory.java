package io.bas.integration.impl.injectors.manual;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.bas.authorisation.HttpClientFactory;
import io.bas.database.model.ConnectorInstance;
import io.bas.database.model.ConnectorType;
import io.bas.executors.InjectorContext;
import io.bas.injectors.manual.ManualContract;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.Integration;
import io.bas.integration.IntegrationFactory;
import io.bas.service.InjectExpectationService;
import io.bas.service.InjectorService;
import io.bas.service.catalog_connectors.CatalogConnectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ManualInjectorIntegrationFactory extends IntegrationFactory {

  private final ManualContract manualContract;
  private final InjectorContext injectorContext;

  private final ConnectorInstanceService connectorInstanceService;
  private final InjectorService injectorService;
  private final InjectExpectationService injectExpectationService;

  private final ComponentRequestEngine componentRequestEngine;

  public ManualInjectorIntegrationFactory(
      ComponentRequestEngine componentRequestEngine,
      ConnectorInstanceService connectorInstanceService,
      CatalogConnectorService catalogConnectorService,
      ManualContract manualContract,
      InjectorContext injectorContext,
      InjectorService injectorService,
      InjectExpectationService injectExpectationService,
      HttpClientFactory httpClientFactory) {
    super(connectorInstanceService, catalogConnectorService, httpClientFactory);
    this.componentRequestEngine = componentRequestEngine;
    this.connectorInstanceService = connectorInstanceService;
    this.manualContract = manualContract;
    this.injectorContext = injectorContext;
    this.injectorService = injectorService;
    this.injectExpectationService = injectExpectationService;
  }

  @Override
  protected final String getClassName() {
    return this.getClass().getCanonicalName();
  }

  @Override
  protected void runMigrations() throws Exception {
    // noop
  }

  @Override
  protected void insertCatalogEntry() throws Exception {
    // noop
  }

  @Override
  public List<ConnectorInstance> findRelatedInstances() {
    return List.of(
        connectorInstanceService.createAutostartInstance(
            ManualInjectorIntegration.MANUAL_INJECTOR_ID,
            this.getClassName(),
            ConnectorType.INJECTOR));
  }

  @Override
  public Integration spawn(ConnectorInstance instance)
      throws JsonProcessingException,
          InvocationTargetException,
          NoSuchMethodException,
          InstantiationException,
          IllegalAccessException {
    return new ManualInjectorIntegration(
        componentRequestEngine,
        instance,
        connectorInstanceService,
        manualContract,
        injectorContext,
        injectorService,
        injectExpectationService);
  }
}
