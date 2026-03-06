package io.bas.integration.impl.injectors.challenge;

import io.bas.database.model.ConnectorInstance;
import io.bas.database.repository.ChallengeRepository;
import io.bas.executors.InjectorContext;
import io.bas.healthcheck.enums.ExternalServiceDependency;
import io.bas.injectors.challenge.ChallengeContract;
import io.bas.injectors.challenge.ChallengeExecutor;
import io.bas.injectors.email.service.EmailService;
import io.bas.integration.ComponentRequestEngine;
import io.bas.integration.IntegrationInMemory;
import io.bas.integration.QualifiedComponent;
import io.bas.service.InjectExpectationService;
import io.bas.service.InjectorService;
import io.bas.service.connector_instances.ConnectorInstanceService;
import java.util.List;

public class ChallengeInjectorIntegration extends IntegrationInMemory {
  private static final String CHALLENGE_INJECTOR_NAME = "Challenges";
  public static final String CHALLENGE_INJECTOR_ID = "49229430-b5b5-431f-ba5b-f36f599b0233";

  private final ChallengeContract challengeContract;
  private final InjectorContext injectorContext;

  private final EmailService emailService;
  private final InjectorService injectorService;
  private final InjectExpectationService injectExpectationService;
  private final ChallengeRepository challengeRepository;

  @QualifiedComponent(identifier = {ChallengeContract.TYPE, CHALLENGE_INJECTOR_ID})
  private ChallengeExecutor challengeExecutor;

  public ChallengeInjectorIntegration(
      ComponentRequestEngine componentRequestEngine,
      ConnectorInstance connectorInstance,
      ConnectorInstanceService connectorInstanceService,
      ChallengeContract challengeContract,
      InjectorContext injectorContext,
      EmailService emailService,
      InjectorService injectorService,
      InjectExpectationService injectExpectationService,
      ChallengeRepository challengeRepository) {
    super(componentRequestEngine, connectorInstance, connectorInstanceService);
    this.injectorService = injectorService;
    this.challengeContract = challengeContract;
    this.challengeRepository = challengeRepository;
    this.emailService = emailService;
    this.injectorContext = injectorContext;
    this.injectExpectationService = injectExpectationService;
  }

  @Override
  protected void innerStart() throws Exception {
    injectorService.registerBuiltinInjector(
        CHALLENGE_INJECTOR_ID,
        CHALLENGE_INJECTOR_NAME,
        challengeContract,
        false,
        "capture-the-flag",
        null,
        null,
        false,
        List.of(ExternalServiceDependency.SMTP, ExternalServiceDependency.IMAP));
    this.challengeExecutor =
        new ChallengeExecutor(
            injectorContext, challengeRepository, emailService, injectExpectationService);
  }

  @Override
  protected void innerStop() {
    // it is not possible to stop this integration
  }
}
