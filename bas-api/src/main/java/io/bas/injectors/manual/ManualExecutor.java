package io.bas.injectors.manual;

import io.bas.database.model.Execution;
import io.bas.database.model.ExecutionTrace;
import io.bas.database.model.ExecutionTraceAction;
import io.bas.execution.ExecutableInject;
import io.bas.executors.Injector;
import io.bas.executors.InjectorContext;
import io.bas.injectors.manual.model.ManualContent;
import io.bas.model.ExecutionProcess;
import io.bas.model.Expectation;
import io.bas.model.expectation.ManualExpectation;
import io.bas.service.InjectExpectationService;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.stream.Stream;

public class ManualExecutor extends Injector {

  private final InjectExpectationService injectExpectationService;

  public ManualExecutor(
      InjectorContext context, final InjectExpectationService injectExpectationService) {
    super(context);
    this.injectExpectationService = injectExpectationService;
  }

  @Override
  public ExecutionProcess process(
      @NotNull final Execution execution, @NotNull final ExecutableInject injection)
      throws Exception {

    ManualContent content = contentConvert(injection, ManualContent.class);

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
    execution.addTrace(
        ExecutionTrace.getNewSuccessTrace(
            "Manual inject execution", ExecutionTraceAction.COMPLETE));
    return new ExecutionProcess(false);
  }
}
