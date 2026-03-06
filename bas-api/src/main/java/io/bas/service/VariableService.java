package io.bas.service;

import static io.bas.helper.StreamHelper.fromIterable;
import static java.time.Instant.now;

import io.bas.database.model.Variable;
import io.bas.database.repository.VariableRepository;
import io.bas.database.specification.VariableSpecification;
import io.bas.rest.exception.ElementNotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class VariableService {

  private final VariableRepository variableRepository;

  public Variable createVariable(@NotNull final Variable variable) {
    return this.variableRepository.save(variable);
  }

  public List<Variable> createVariables(@NotNull final List<Variable> variables) {
    return fromIterable(this.variableRepository.saveAll(variables));
  }

  public Variable variable(@NotBlank final String variableId) {
    return this.variableRepository
        .findById(variableId)
        .orElseThrow(
            () -> new ElementNotFoundException("Variable not found with id: " + variableId));
  }

  public List<Variable> variablesFromExercise(@NotBlank final String exerciseId) {
    return this.variableRepository.findAll(VariableSpecification.fromExercise(exerciseId));
  }

  public List<Variable> variablesFromScenario(@NotBlank final String scenarioId) {
    return this.variableRepository.findAll(VariableSpecification.fromScenario(scenarioId));
  }

  public Variable updateVariable(@NotNull final Variable variable) {
    variable.setUpdatedAt(now());
    return this.variableRepository.save(variable);
  }

  public void deleteVariable(@NotBlank final String variableId) {
    this.variableRepository.deleteById(variableId);
  }

  public void copyVariableFromScenarioForSimulation(
      @NotBlank final String scenarioId, @NotBlank final String exerciseId) {
    this.variableRepository.copyVariableFromScenarioForSimulation(scenarioId, exerciseId);
  }
}
