package io.bas.service;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.bas.IntegrationTest;
import io.bas.database.model.NotificationRule;
import io.bas.database.model.NotificationRuleResourceType;
import io.bas.database.model.NotificationRuleTrigger;
import io.bas.database.model.NotificationRuleType;
import io.bas.database.repository.NotificationRuleRepository;
import io.bas.service.scenario.ScenarioService;
import io.bas.utilstest.RabbitMQTestListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestExecutionListeners;

@SpringBootTest
@TestExecutionListeners(
    value = {RabbitMQTestListener.class},
    mergeMode = TestExecutionListeners.MergeMode.MERGE_WITH_DEFAULTS)
public class NotificationRuleServiceTest extends IntegrationTest {

  @Mock private NotificationRuleRepository notificationRuleRepository;

  @Mock private EmailNotificationService emailNotificationService;

  @Mock private UserService userService;

  @Mock private ScenarioService scenarioService;

  @Mock private PlatformSettingsService platformSettingsService;

  @InjectMocks private NotificationRuleService notificationRuleService;

  @Test
  public void test_activateNotificationRules() {

    Map<String, String> data = new HashMap<>();
    NotificationRule rule = new NotificationRule();
    rule.setResourceId("id");
    rule.setNotificationResourceType(NotificationRuleResourceType.SCENARIO);
    rule.setType(NotificationRuleType.EMAIL);
    rule.setSubject("subject");
    rule.setTrigger(NotificationRuleTrigger.DIFFERENCE);
    when(notificationRuleRepository.findNotificationRuleByResourceAndTrigger(
            rule.getResourceId(), rule.getTrigger()))
        .thenReturn(List.of(rule));

    notificationRuleService.activateNotificationRules(
        rule.getResourceId(), rule.getTrigger(), data);

    verify(emailNotificationService).sendNotification(rule, data);
  }
}
