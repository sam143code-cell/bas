package io.bas.rest.helper.queue.executor;

import io.bas.rest.inject.form.InjectExecutionCallback;
import io.bas.rest.inject.service.BatchingInjectStatusService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BatchExecutionTraceExecutor {

  private final BatchingInjectStatusService batchingInjectStatusService;

  public List<InjectExecutionCallback> handleInjectExecutionCallbackList(
      List<InjectExecutionCallback> injectExecutionCallbacks) {
    return batchingInjectStatusService.handleInjectExecutionCallback(injectExecutionCallbacks);
  }
}
