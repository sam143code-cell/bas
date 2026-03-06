package io.bas.utils.fixtures;

import static io.bas.expectation.ExpectationType.*;

import io.bas.database.model.InjectExpectation;
import io.bas.expectation.ExpectationType;
import io.bas.utils.InjectExpectationResultUtils.ExpectationResultsByType;
import io.bas.utils.InjectExpectationResultUtils.ResultDistribution;
import java.util.List;

public class ExpectationResultByTypeFixture {
  public static ExpectationResultsByType createDefaultExpectationResultsByType(
      ExpectationType type,
      InjectExpectation.EXPECTATION_STATUS avgResult,
      int successCount,
      int pendingCount,
      int partialCount,
      int failureCount) {
    return new ExpectationResultsByType(
        type,
        avgResult,
        List.of(
            new ResultDistribution(SUCCESS_ID, type.successLabel, successCount),
            new ResultDistribution(PENDING_ID, type.pendingLabel, pendingCount),
            new ResultDistribution(PARTIAL_ID, type.partialLabel, partialCount),
            new ResultDistribution(FAILED_ID, type.failureLabel, failureCount)));
  }
}
