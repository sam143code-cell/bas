package io.bas.integration.impl.executors.bas;

import io.bas.database.model.ConnectorInstance;
import io.bas.database.model.Endpoint;
import io.bas.database.repository.AssetAgentJobRepository;
import io.bas.executors.ExecutorService;
import io.bas.executors.bas.service.BASExecutorContextService;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.Integration;
import io.bas.integration.QualifiedComponent;
import io.bas.service.connector_instances.ConnectorInstanceService;

public class BASExecutorIntegration extends Integration {
  private final ExecutorService executorService;
  private final AssetAgentJobRepository assetAgentJobRepository;

  public static final String OPENAEV_EXECUTOR_ID = "2f9a0936-c327-4e95-b406-d161d32a2501";
  public static final String OPENAEV_EXECUTOR_TYPE = "bas_agent";
  public static final String OPENAEV_EXECUTOR_NAME = "BAS Agent";
  public static final String OPENAEV_EXECUTOR_DOCUMENTATION_LINK =
      "https://docs.bas.io/latest/usage/bas-agent/";
  public static final String OPENAEV_EXECUTOR_BACKGROUND_COLOR = "#001BDB";

  @QualifiedComponent(identifier = OPENAEV_EXECUTOR_NAME)
  private BASExecutorContextService openAEVExecutorContextService;

  public BASExecutorIntegration(
      ConnectorInstance connectorInstance,
      ConnectorInstanceService connectorInstanceService,
      ExecutorService executorService,
      AssetAgentJobRepository assetAgentJobRepository,
      ComponentRequestEngine componentRequestEngine) {
    super(componentRequestEngine, connectorInstance, connectorInstanceService);
    this.assetAgentJobRepository = assetAgentJobRepository;
    this.executorService = executorService;
  }

  @Override
  protected void innerStart() throws Exception {
    executorService.register(
        OPENAEV_EXECUTOR_ID,
        OPENAEV_EXECUTOR_TYPE,
        OPENAEV_EXECUTOR_NAME,
        OPENAEV_EXECUTOR_DOCUMENTATION_LINK,
        OPENAEV_EXECUTOR_BACKGROUND_COLOR,
        getClass().getResourceAsStream("/img/icon-bas.png"),
        getClass().getResourceAsStream("/img/banner-bas.png"),
        new String[] {
          Endpoint.PLATFORM_TYPE.Windows.name(),
          Endpoint.PLATFORM_TYPE.Linux.name(),
          Endpoint.PLATFORM_TYPE.MacOS.name()
        });

    this.openAEVExecutorContextService = new BASExecutorContextService(assetAgentJobRepository);
  }

  @Override
  protected void refresh() throws Exception {
    // Nothing to refresh from DB
  }

  @Override
  protected void innerStop() {
    // it is not possible to stop this integration
  }
}
