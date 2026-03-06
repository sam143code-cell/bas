package io.bas.engine.api;

import io.bas.database.model.CustomDashboardParameters;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StructuralHistogramRuntime extends Runtime {
  private StructuralHistogramWidget widget;

  public StructuralHistogramRuntime(
      StructuralHistogramWidget widget,
      Map<String, String> parameters,
      Map<String, CustomDashboardParameters> definitionParameters) {
    this.widget = widget;
    this.parameters = parameters;
    this.definitionParameters = definitionParameters;
  }
}
