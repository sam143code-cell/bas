package io.bas.utils.fixtures;

import io.bas.database.model.Agent;
import io.bas.database.model.AssetAgentJob;

public class AssetAgentJobFixture {

  public static AssetAgentJob createDefaultAssetAgentJob(Agent agent) {
    AssetAgentJob assetAgentJob = new AssetAgentJob();
    assetAgentJob.setCommand("whoami");
    assetAgentJob.setAgent(agent);
    return assetAgentJob;
  }
}
