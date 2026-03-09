package io.bas.injectors.challenge;

import static io.bas.database.model.ExecutionTrace.getNewErrorTrace;
import static io.bas.database.model.ExecutionTrace.getNewSuccessTrace;
import static io.bas.helper.StreamHelper.fromIterable;
import static io.bas.injectors.challenge.ChallengeContract.CHALLENGE_PUBLISH;

import io.bas.database.model.*;
import io.bas.database.repository.ChallengeRepository;
import io.bas.execution.ExecutableInject;
import io.bas.execution.ExecutionContext;
import io.bas.executors.Injector;
import io.bas.executors.InjectorContext;
import io.bas.injectors.challenge.model.ChallengeContent;
import io.bas.injectors.challenge.model.ChallengeVariable;
import io.bas.injectors.email.service.EmailService;
import io.bas.model.ExecutionProcess;
import io.bas.model.Expectation;
import io.bas.model.expectation.ChallengeExpectation;
import io.bas.model.expectation.ManualExpectation;
import io.bas.service.InjectExpectationService;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.springframework.beans.factory.annotation.Value;

public class ChallengeExecutor extends Injector {

  private final ChallengeRepository challengeRepository;
  private final EmailService emailService;
  private final InjectExpectationService injectExpectationService;

  public ChallengeExecutor(
      InjectorContext context,
      ChallengeRepository challengeRepository,
      EmailService emailService,
      InjectExpectationService injectExpectationService) {
    super(context);
    this.challengeRepository = challengeRepository;
    this.emailService = emailService;
    this.injectExpectationService = injectExpectationService;
  }

  @Value("${bas.mail.imap.enabled}")
  private boolean imapEnabled;

  private String buildChallengeUri(
      ExecutionContext executionContext, Exercise exercise, Challenge challenge) {
    String userId = executionContext.getUser().getId();
    String challengeId = challenge.getId();
    String exerciseId = exercise.getId();
    return this.context.getBasConfig().getBaseUrl()
        + "/challenges/"
        + exerciseId
        + "?user="
        + userId
        + "&challenge="
        + challengeId;
  }

  @Override
  public ExecutionProcess process(
      @NotNull final Execution execution, @NotNull final ExecutableInject injection) {
    try {
      ChallengeContent content = contentConvert(injection, ChallengeContent.class);
      List<Challenge> challenges =
          fromIterable(challengeRepository.findAllById(content.getChallenges()));
      if (challenges.isEmpty()) {
        throw new UnsupportedOperationException("Inject needs at least one challenge");
      }
      String contract =
          injection
              .getInjection()
              .getInject()
              .getInjectorContract()
              .map(InjectorContract::getId)
              .orElseThrow(
                  () -> new UnsupportedOperationException("Inject does not have a contract"));

      if (contract.equals(CHALLENGE_PUBLISH)) {
        // Challenge publishing is only linked to execution date of this inject.
        String challengeNames =
            challenges.stream().map(Challenge::getName).collect(Collectors.joining(","));
        String publishedMessage = "Challenges (" + challengeNames + ") marked as published";
        execution.addTrace(getNewSuccessTrace(publishedMessage, ExecutionTraceAction.COMPLETE));
        // Send the publication message.
        Exercise exercise = injection.getInjection().getExercise();
        String from = exercise.getFrom();
        List<String> replyTos = exercise.getReplyTos();
        List<ExecutionContext> users = injection.getUsers();
        List<Document> documents =
            injection.getInjection().getInject().getDocuments().stream()
                .filter(InjectDocument::isAttached)
                .map(InjectDocument::getDocument)
                .toList();
        List<DataAttachment> attachments = resolveAttachments(execution, injection, documents);
        String message = content.buildMessage(injection, imapEnabled);
        boolean encrypted = content.isEncrypted();
        users.forEach(
            userInjectContext -> {
              try {
                // Put the challenges variables in the injection context
                List<ChallengeVariable> challengeVariables =
                    challenges.stream()
                        .map(
                            challenge ->
                                new ChallengeVariable(
                                    challenge.getId(),
                                    challenge.getName(),
                                    buildChallengeUri(userInjectContext, exercise, challenge)))
                        .toList();
                userInjectContext.put("challenges", challengeVariables);
                // Send the email.
                emailService.sendEmail(
                    execution,
                    List.of(userInjectContext),
                    from,
                    replyTos,
                    content.getInReplyTo(),
                    encrypted,
                    content.getSubject(),
                    message,
                    attachments);
              } catch (Exception e) {
                execution.addTrace(getNewErrorTrace(e.getMessage(), ExecutionTraceAction.COMPLETE));
              }
            });
        // Return expectations
        List<Expectation> expectations = new ArrayList<>();
        if (!content.getExpectations().isEmpty()) {
          expectations.addAll(
              content.getExpectations().stream()
                  .flatMap(
                      (entry) ->
                          switch (entry.getType()) {
                            case MANUAL -> Stream.of((Expectation) new ManualExpectation(entry));
                            case CHALLENGE ->
                                challenges.stream()
                                    .map(
                                        challenge ->
                                            (Expectation)
                                                new ChallengeExpectation(entry, challenge));
                            default -> Stream.of();
                          })
                  .toList());
        }

        injectExpectationService.buildAndSaveInjectExpectations(injection, expectations);

        return new ExecutionProcess(false);
      } else {
        throw new UnsupportedOperationException("Unknown contract " + contract);
      }
    } catch (Exception e) {
      execution.addTrace(getNewErrorTrace(e.getMessage(), ExecutionTraceAction.COMPLETE));
    }
    return new ExecutionProcess(false);
  }
}
