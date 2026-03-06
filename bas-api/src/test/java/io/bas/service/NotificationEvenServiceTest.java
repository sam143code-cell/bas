package io.bas.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;

import io.bas.IntegrationTest;
import io.bas.database.model.NotificationRuleResourceType;
import io.bas.notification.handler.ScenarioNotificationEventHandler;
import io.bas.notification.model.NotificationEvent;
import io.bas.notification.model.NotificationEventType;
import io.bas.utilstest.RabbitMQTestListener;
import java.time.Instant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.test.context.TestExecutionListeners;

@SpringBootTest
@TestExecutionListeners(
    value = {RabbitMQTestListener.class},
    mergeMode = TestExecutionListeners.MergeMode.MERGE_WITH_DEFAULTS)
public class NotificationEvenServiceTest extends IntegrationTest {

  @Mock private ApplicationEventPublisher appPublisher;
  @Mock private ScenarioNotificationEventHandler scenarioNotificationEventHandler;
  @Mock private ThreadPoolTaskScheduler taskScheduler;

  private NotificationEventService notificationEventService;

  @BeforeEach
  public void setUp() {
    notificationEventService =
        new NotificationEventService(appPublisher, scenarioNotificationEventHandler, taskScheduler);
  }

  @Test
  public void test_handleEvent() {
    NotificationEvent notificationEvent =
        NotificationEvent.builder()
            .eventType(NotificationEventType.SIMULATION_COMPLETED)
            .resourceType(NotificationRuleResourceType.SCENARIO)
            .timestamp(Instant.now())
            .resourceId("id")
            .build();
    notificationEventService.handleNotificationEvent(notificationEvent);
    verify(scenarioNotificationEventHandler).handle(notificationEvent);
  }

  @Test
  public void test_send_event() {
    NotificationEvent notificationEvent =
        NotificationEvent.builder()
            .eventType(NotificationEventType.SIMULATION_COMPLETED)
            .resourceType(NotificationRuleResourceType.SCENARIO)
            .timestamp(Instant.now())
            .resourceId("id")
            .build();
    notificationEventService.sendNotificationEvent(notificationEvent);
    verify(appPublisher).publishEvent(notificationEvent);
  }
}
