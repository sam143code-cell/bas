package io.bas.utils.mapper;

import io.bas.database.model.Asset;
import io.bas.database.model.AssetGroup;
import io.bas.database.model.Tag;
import io.bas.rest.asset_group.form.AssetGroupOutput;
import io.bas.rest.asset_group.form.AssetGroupSimple;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetGroupMapper {

  public AssetGroupSimple toAssetGroupSimple(AssetGroup assetGroup) {
    return AssetGroupSimple.builder().id(assetGroup.getId()).name(assetGroup.getName()).build();
  }

  public AssetGroupOutput toAssetGroupOutput(AssetGroup assetGroup) {
    return AssetGroupOutput.builder()
        .id(assetGroup.getId())
        .name(assetGroup.getName())
        .description(assetGroup.getDescription())
        .dynamicFilter(assetGroup.getDynamicFilter())
        .assets(assetGroup.getAssets().stream().map(Asset::getId).collect(Collectors.toSet()))
        .tags(assetGroup.getTags().stream().map(Tag::getName).collect(Collectors.toSet()))
        .build();
  }
}
