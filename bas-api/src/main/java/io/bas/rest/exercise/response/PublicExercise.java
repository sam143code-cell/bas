package io.bas.rest.exercise.response;

import io.bas.database.model.Exercise;
import io.bas.rest.challenge.output.PublicEntity;
import lombok.Getter;

@Getter
public class PublicExercise extends PublicEntity {

  public PublicExercise(Exercise exercise) {
    setId(exercise.getId());
    setName(exercise.getName());
    setDescription(exercise.getDescription());
  }
}
