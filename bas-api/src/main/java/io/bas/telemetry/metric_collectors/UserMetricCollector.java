package io.bas.telemetry.metric_collectors;

import io.bas.service.user_events.UserEventService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserMetricCollector {

  private final MetricRegistry metricRegistry;
  private final UserEventService userEventService;

  @PostConstruct
  public void init() {
    metricRegistry.registerGauge(
        "count_logins_per_day",
        "Count daily logins for BAS users",
        () -> this.userEventService.averageDailySuccessLogins(1));
  }
}
