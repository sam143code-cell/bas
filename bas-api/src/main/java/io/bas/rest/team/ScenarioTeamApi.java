package io.bas.rest.team;

import static io.bas.database.specification.TeamSpecification.*;
import static io.bas.rest.scenario.ScenarioApi.SCENARIO_URI;

import io.bas.aop.RBAC;
import io.bas.database.model.Action;
import io.bas.database.model.ResourceType;
import io.bas.database.model.Team;
import io.bas.rest.helper.RestBehavior;
import io.bas.rest.team.output.TeamOutput;
import io.bas.service.TeamService;
import io.bas.utils.pagination.SearchPaginationInput;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
public class ScenarioTeamApi extends RestBehavior {

  private final TeamService teamService;

  @PostMapping(SCENARIO_URI + "/{scenarioId}/teams/search")
  @RBAC(
      resourceId = "#scenarioId",
      actionPerformed = Action.READ,
      resourceType = ResourceType.SCENARIO)
  @Transactional(readOnly = true)
  public Page<TeamOutput> teams(
      @PathVariable @NotBlank final String scenarioId,
      @RequestBody @Valid SearchPaginationInput searchPaginationInput,
      @RequestParam
          @Schema(
              description =
                  "Controls which teams to retrieve - true: Only teams that are part of the scenario")
          final boolean contextualOnly) {
    Specification<Team> teamSpecification;
    if (!contextualOnly) {
      teamSpecification = contextual(false).or(fromScenario(scenarioId));
      // contextual(false) => Teams that exist independently, not created from a specific context
      // (scenario or simulation)
    } else {
      teamSpecification = fromScenario(scenarioId);
    }
    return this.teamService.teamPagination(searchPaginationInput, teamSpecification);
  }
}
