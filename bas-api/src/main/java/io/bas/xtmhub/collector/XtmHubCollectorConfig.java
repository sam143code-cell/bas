package io.bas.xtmhub.collector;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Data
public class XtmHubCollectorConfig {

  @Value("${bas.xtm.hub.collector.enable:${bas.xtm.hub.collector.enable:false}}")
  private boolean enable;

  @NotBlank
  @Value("${bas.xtm.hub.collector.id:${bas.xtm.hub.collector.id:#{null}}}")
  private String id;

  // period between two connectivity checks, default to 1 hour in milliseconds.
  @NotBlank
  @Value(
      "${bas.xtm.hub.collector.connectivity-check-interval:${bas.xtm.hub.collector.connectivity-check-interval:3600000}}")
  private Integer connectivityCheckInterval;
}
