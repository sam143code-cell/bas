package io.bas.integration.impl.injectors.challenge;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.bas.authorisation.HttpClientFactory;
import io.bas.database.model.ConnectorInstance;
import io.bas.database.model.ConnectorType;
import io.bas.database.repository.ChallengeRepository;
import io.bas.executors.InjectorContext;
import io.bas.injectors.challenge.ChallengeContract;
import io.bas.injectors.email.service.EmailService;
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
public class ChallengeInjectorIntegrationFactory extends IntegrationFactory {

  private final ChallengeContract challengeContract;
  private final InjectorContext injectorContext;

  private final ConnectorInstanceService connectorInstanceService;
  private final InjectorService injectorService;
  private final EmailService emailService;
  private final InjectExpectationService injectExpectationService;

  private final ComponentRequestEngine componentRequestEngine;
  private final ChallengeRepository challengeRepository;

  public ChallengeInjectorIntegrationFactory(
      ComponentRequestEngine componentRequestEngine,
      ConnectorInstanceService connectorInstanceService,
      CatalogConnectorService catalogConnectorService,
      ChallengeContract challengeContract,
      InjectorContext injectorContext,
      EmailService emailService,
      InjectorService injectorService,
      InjectExpectationService injectExpectationService,
      ChallengeRepository challengeRepository,
      HttpClientFactory httpClientFactory) {
    super(connectorInstanceService, catalogConnectorService, httpClientFactory);
    this.componentRequestEngine = componentRequestEngine;
    this.connectorInstanceService = connectorInstanceService;
    this.challengeContract = challengeContract;
    this.injectorContext = injectorContext;
    this.emailService = emailService;
    this.injectorService = injectorService;
    this.injectExpectationService = injectExpectationService;
    this.challengeRepository = challengeRepository;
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
            ChallengeInjectorIntegration.CHALLENGE_INJECTOR_ID,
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
    return new ChallengeInjectorIntegration(
        componentRequestEngine,
        instance,
        connectorInstanceService,
        challengeContract,
        injectorContext,
        emailService,
        injectorService,
        injectExpectationService,
        challengeRepository);
  }
}
