package io.bas.rest.finding;

import io.bas.database.model.*;
import io.bas.injector_contract.outputs.InjectorContractContentOutputElement;
import org.jetbrains.annotations.NotNull;

public final class FindingUtils {

  private FindingUtils() {}

  public static Finding createFinding(@NotNull final InjectorContractContentOutputElement element) {
    Finding finding = new Finding();
    finding.setType(element.getType());
    finding.setField(element.getField());
    finding.setLabels(element.getLabels());
    return finding;
  }
}
