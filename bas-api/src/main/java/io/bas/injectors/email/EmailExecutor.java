package io.bas.injectors.email;

import static io.bas.database.model.ExecutionTrace.getNewErrorTrace;
import static io.bas.injectors.email.EmailContract.EMAIL_GLOBAL;

import io.bas.database.model.*;
import io.bas.execution.ExecutableInject;
import io.bas.execution.ExecutionContext;
import io.bas.executors.Injector;
import io.bas.executors.InjectorContext;
import io.bas.injectors.email.model.EmailContent;
import io.bas.injectors.email.service.EmailService;
import io.bas.model.ExecutionProcess;
import io.bas.model.Expectation;
import io.bas.model.expectation.ManualExpectation;
import io.bas.service.InjectExpectationService;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.beans.factory.annotation.Value;

public class EmailExecutor extends Injector {

  private final EmailService emailService;
  private final InjectExpectationService injectExpectationService;

  @Value("${bas.mail.imap.enabled}")
  private boolean imapEnabled;

  public EmailExecutor(
      InjectorContext injectorContext,
      EmailService emailService,
      InjectExpectationService injectExpectationService) {
    super(injectorContext);
    this.emailService = emailService;
    this.injectExpectationService = injectExpectationService;
  }

  private void sendMulti(
      Execution execution,
      List<ExecutionContext> users,
      String from,
      List<String> replyTos,
      String inReplyTo,
      String subject,
      String message,
      List<DataAttachment> attachments) {
    try {
      emailService.sendEmail(
          execution, users, from, replyTos, inReplyTo, subject, message, attachments);
    } catch (Exception e) {
      execution.addTrace(getNewErrorTrace(e.getMessage(), ExecutionTraceAction.COMPLETE));
    }
  }

  private void sendSingle(
      Execution execution,
      List<ExecutionContext> users,
      String from,
      List<String> replyTos,
      String inReplyTo,
      boolean mustBeEncrypted,
      String subject,
      String message,
      List<DataAttachment> attachments) {
    users.forEach(
        user -> {
          try {
            emailService.sendEmail(
                execution,
                List.of(user),
                from,
                replyTos,
                inReplyTo,
                mustBeEncrypted,
                subject,
                message,
                attachments);
          } catch (Exception e) {
            execution.addTrace(getNewErrorTrace(e.getMessage(), ExecutionTraceAction.COMPLETE));
          }
        });
  }

  @Override
  public ExecutionProcess process(
      @NotNull final Execution execution, @NotNull final ExecutableInject injection)
      throws Exception {
    Inject inject = injection.getInjection().getInject();
    EmailContent content = contentConvert(injection, EmailContent.class);
    List<Document> documents =
        inject.getDocuments().stream()
            .filter(InjectDocument::isAttached)
            .map(InjectDocument::getDocument)
            .toList();
    List<DataAttachment> attachments = resolveAttachments(execution, injection, documents);
    String inReplyTo = content.getInReplyTo();
    String subject = content.getSubject();
    String message = content.buildMessage(injection, this.imapEnabled);
    boolean mustBeEncrypted = content.isEncrypted();
    // Resolve the attachments only once
    List<ExecutionContext> users = injection.getUsers();
    if (users.isEmpty()) {
      throw new UnsupportedOperationException("Email needs at least one user");
    }
    Exercise exercise = injection.getInjection().getExercise();
    String from =
        exercise != null ? exercise.getFrom() : this.context.getBasConfig().getDefaultMailer();
    List<String> replyTos =
        exercise != null
            ? exercise.getReplyTos()
            : new ArrayList<>(List.of(this.context.getBasConfig().getDefaultReplyTo()));
    //noinspection SwitchStatementWithTooFewBranches
    switch (inject
        .getInjectorContract()
        .map(InjectorContract::getId)
        .orElseThrow(() -> new UnsupportedOperationException("Inject does not have a contract"))) {
      case EMAIL_GLOBAL ->
          sendMulti(execution, users, from, replyTos, inReplyTo, subject, message, attachments);
      default ->
          sendSingle(
              execution,
              users,
              from,
              replyTos,
              inReplyTo,
              mustBeEncrypted,
              subject,
              message,
              attachments);
    }
    List<Expectation> expectations =
        content.getExpectations().stream()
            .flatMap(
                (entry) ->
                    switch (entry.getType()) {
                      case MANUAL -> Stream.of((Expectation) new ManualExpectation(entry));
                      default -> Stream.of();
                    })
            .toList();

    injectExpectationService.buildAndSaveInjectExpectations(injection, expectations);

    return new ExecutionProcess(false);
  }
}
