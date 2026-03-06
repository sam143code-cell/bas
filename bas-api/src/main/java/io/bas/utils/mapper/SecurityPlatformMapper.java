package io.bas.utils.mapper;

import io.bas.database.model.SecurityPlatform;
import io.bas.rest.document.form.RelatedEntityOutput;
import java.util.Set;
import java.util.stream.Collectors;

public final class SecurityPlatformMapper {

  private SecurityPlatformMapper() {}

  public static Set<RelatedEntityOutput> toRelatedEntityOutputs(
      Set<SecurityPlatform> securityPlatforms) {
    return securityPlatforms.stream()
        .map(securityPlatform -> toRelatedEntityOutput(securityPlatform))
        .collect(Collectors.toSet());
  }

  private static RelatedEntityOutput toRelatedEntityOutput(SecurityPlatform securityPlatform) {
    return RelatedEntityOutput.builder()
        .id(securityPlatform.getId())
        .name(securityPlatform.getName())
        .build();
  }
}
