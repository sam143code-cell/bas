package io.bas.rest.inject.output;

import io.bas.database.model.Agent;
import io.bas.database.model.Asset;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public record AgentsAndAssetsAgentless(
    @NotNull Set<Agent> agents, @NotNull Set<Asset> assetsAgentless) {}
