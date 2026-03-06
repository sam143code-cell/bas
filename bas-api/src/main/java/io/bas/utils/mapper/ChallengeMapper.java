package io.bas.utils.mapper;

import io.bas.database.model.Challenge;
import io.bas.rest.document.form.RelatedEntityOutput;
import java.util.Set;
import java.util.stream.Collectors;

public final class ChallengeMapper {

  private ChallengeMapper() {}

  public static Set<RelatedEntityOutput> toRelatedEntityOutputs(Set<Challenge> challenges) {
    return challenges.stream()
        .map(ChallengeMapper::toRelatedEntityOutput)
        .collect(Collectors.toSet());
  }

  private static RelatedEntityOutput toRelatedEntityOutput(Challenge challenge) {
    return RelatedEntityOutput.builder().id(challenge.getId()).name(challenge.getName()).build();
  }
}
