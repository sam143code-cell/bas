package io.bas.executors.tanium.service;

import static io.bas.integration.impl.executors.tanium.TaniumExecutorIntegration.TANIUM_EXECUTOR_TYPE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import io.bas.database.model.Agent;
import io.bas.executors.tanium.config.TaniumExecutorConfig;
import io.bas.executors.tanium.model.TaniumAction;
import io.bas.service.AgentService;
import io.bas.utils.fixtures.AgentFixture;
import io.bas.utils.fixtures.EndpointFixture;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class TaniumGarbageCollectorServiceTest {

  @Mock private AgentService agentService;
  @Mock private TaniumExecutorContextService taniumExecutorContextService;
  @Mock private TaniumExecutorConfig config;

  @InjectMocks private TaniumGarbageCollectorService taniumGarbageCollectorService;

  @Test
  void test_run_garbageCollector_withCrowdstrikeAgents() {
    // Init datas
    Agent agent = AgentFixture.createDefaultAgentService();
    agent.setAsset(EndpointFixture.createEndpoint());
    when(agentService.getAgentsByExecutorType(TANIUM_EXECUTOR_TYPE)).thenReturn(List.of(agent));
    when(config.getWindowsPackageId()).thenReturn(12345);
    // Run method to test
    taniumGarbageCollectorService.run();
    // Asserts
    ArgumentCaptor<List<TaniumAction>> actionsCaptor = ArgumentCaptor.forClass(List.class);
    verify(taniumExecutorContextService).executeActions(actionsCaptor.capture());
    assertEquals(1, actionsCaptor.getValue().size());
    TaniumAction taniumAction = actionsCaptor.getValue().get(0);
    assertEquals(12345, taniumAction.getScriptId());
    assertEquals(
        "R2V0LUNoaWxkSXRlbSAtUGF0aCAiQzpcUHJvZ3JhbSBGaWxlcyAoeDg2KVxGaWxpZ3JhblxPQUVWIEFnZW50XHBheWxvYWRzIiwiQzpcUHJvZ3JhbSBGaWxlcyAoeDg2KVxGaWxpZ3JhblxPQUVWIEFnZW50XHJ1bnRpbWVzIiAtRGlyZWN0b3J5IC1SZWN1cnNlIHwgV2hlcmUtT2JqZWN0IHskXy5DcmVhdGlvblRpbWUgLWx0IChHZXQtRGF0ZSkuQWRkSG91cnMoLTI0KX0gfCBSZW1vdmUtSXRlbSAtUmVjdXJzZSAtRm9yY2U=",
        taniumAction.getCommandEncoded());
    assertEquals(agent.getExternalReference(), taniumAction.getAgentExternalReference());
  }
}
