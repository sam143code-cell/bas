package io.bas.rest.tag_rule.form;

import io.bas.database.model.AssetGroup;
import io.bas.database.model.TagRule;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class TagRuleMapper {
  public TagRuleOutput toTagRuleOutput(final TagRule tagRule) {
    return TagRuleOutput.builder()
        .id(tagRule.getId())
        .tagName(tagRule.getTag().getName())
        .isProtected(tagRule.isProtected())
        .assetGroups(
            tagRule.getAssetGroups().stream()
                .collect(Collectors.toMap(AssetGroup::getId, AssetGroup::getName)))
        .build();
  }
}
