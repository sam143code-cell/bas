package io.bas.rest.challenge;

import static io.bas.config.BASAnonymous.ANONYMOUS;
import static io.bas.helper.StreamHelper.fromIterable;
import static io.bas.injectors.challenge.ChallengeContract.CHALLENGE_PUBLISH;
import static io.bas.rest.challenge.ChallengeHelper.resolveChallengeIds;
import static io.bas.rest.exercise.ExerciseApi.EXERCISE_URI;

import io.bas.aop.RBAC;
import io.bas.database.model.*;
import io.bas.database.repository.ChallengeRepository;
import io.bas.database.repository.ExerciseRepository;
import io.bas.database.repository.InjectRepository;
import io.bas.database.repository.UserRepository;
import io.bas.database.specification.InjectSpecification;
import io.bas.rest.challenge.form.ChallengeTryInput;
import io.bas.rest.challenge.output.ChallengeOutput;
import io.bas.rest.challenge.response.ChallengeInformation;
import io.bas.rest.challenge.response.SimulationChallengesReader;
import io.bas.rest.exception.ElementNotFoundException;
import io.bas.rest.exception.InputValidationException;
import io.bas.rest.exercise.service.ExerciseService;
import io.bas.rest.helper.RestBehavior;
import io.bas.service.ChallengeService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class SimulationChallengeApi extends RestBehavior {

  private final InjectRepository injectRepository;
  private final ChallengeRepository challengeRepository;
  private final UserRepository userRepository;
  private final ExerciseRepository exerciseRepository;

  private final ChallengeService challengeService;
  private final ExerciseService exerciseService;

  @GetMapping(EXERCISE_URI + "/{exerciseId}/challenges")
  @RBAC(
      resourceId = "#exerciseId",
      actionPerformed = Action.READ,
      resourceType = ResourceType.SIMULATION)
  @Transactional(readOnly = true)
  public Iterable<ChallengeOutput> exerciseChallenges(
      @PathVariable @NotBlank final String exerciseId) {
    List<Inject> injects =
        this.injectRepository.findAll(
            InjectSpecification.fromSimulation(exerciseId)
                .and(InjectSpecification.fromContract(CHALLENGE_PUBLISH)));
    List<String> challengeIds = resolveChallengeIds(injects, this.mapper);
    return fromIterable(this.challengeRepository.findAllById(challengeIds)).stream()
        .map(ChallengeOutput::from)
        .peek(c -> c.setExerciseIds(List.of(exerciseId)))
        .toList();
  }

  @PostMapping("/api/player/challenges/{exerciseId}/{challengeId}/validate")
  @RBAC(skipRBAC = true)
  @jakarta.transaction.Transactional(rollbackOn = Exception.class)
  public SimulationChallengesReader validateChallenge(
      @PathVariable String exerciseId,
      @PathVariable String challengeId,
      @Valid @RequestBody ChallengeTryInput input,
      @RequestParam Optional<String> userId)
      throws InputValidationException {
    validateUUID(exerciseId);
    validateUUID(challengeId);

    final User user = impersonateUser(userRepository, userId);
    if (user.getId().equals(ANONYMOUS)) {
      throw new UnsupportedOperationException("User must be logged or dynamic player is required");
    }
    return challengeService.validateChallenge(exerciseId, challengeId, input, user);
  }

  @GetMapping("/api/player/simulations/{simulationId}/documents")
  @RBAC(skipRBAC = true)
  public List<Document> playerDocuments(
      @PathVariable String simulationId, @RequestParam Optional<String> userId) {
    Optional<Exercise> exerciseOpt = this.exerciseRepository.findById(simulationId);
    final User user = impersonateUser(userRepository, userId);
    if (user.getId().equals(ANONYMOUS)) {
      throw new UnsupportedOperationException("User must be logged or dynamic player is required");
    }
    if (exerciseOpt.isPresent()) {
      if (!exerciseOpt.get().isUserHasAccess(user)
          && !exerciseOpt.get().getUsers().contains(user)) {
        throw new UnsupportedOperationException("The given player is not in this exercise");
      }
      return exerciseService.getExercisePlayerDocuments(exerciseOpt.get());
    } else {
      throw new IllegalArgumentException("Simulation ID not found");
    }
  }

  @GetMapping("/api/observer/simulations/{simulationId}/challenges")
  @RBAC(
      resourceId = "#simulationId",
      actionPerformed = Action.READ,
      resourceType = ResourceType.SIMULATION)
  public SimulationChallengesReader observerChallenges(@PathVariable String simulationId) {
    Exercise exercise =
        exerciseRepository.findById(simulationId).orElseThrow(ElementNotFoundException::new);
    SimulationChallengesReader simulationChallengesReader =
        new SimulationChallengesReader(exercise);
    Iterable<Challenge> challenges = challengeService.getExerciseChallenges(simulationId);
    simulationChallengesReader.setExerciseChallenges(
        fromIterable(challenges).stream()
            .map(challenge -> new ChallengeInformation(challenge, null, 0))
            .toList());
    return simulationChallengesReader;
  }

  @GetMapping("/api/player/simulations/{simulationId}/challenges")
  @RBAC(skipRBAC = true)
  public SimulationChallengesReader playerChallenges(
      @PathVariable String simulationId, @RequestParam Optional<String> userId) {
    final User user = impersonateUser(userRepository, userId);
    if (user.getId().equals(ANONYMOUS)) {
      throw new UnsupportedOperationException("User must be logged or dynamic player is required");
    }
    return challengeService.playerChallenges(simulationId, user);
  }
}
