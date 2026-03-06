package io.bas.service;

import io.bas.rest.settings.PreviewFeature;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PreviewFeatureService {
  private final PlatformSettingsService platformSettingsService;

  @Cacheable("global")
  public boolean isFeatureEnabled(PreviewFeature feature) {
    List<PreviewFeature> enabledFeatures =
        platformSettingsService.findSettings().getEnabledDevFeatures();
    return enabledFeatures.contains(feature);
  }
}
