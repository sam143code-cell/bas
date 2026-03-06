package io.bas.engine.model.assetgroup;

import io.bas.annotation.Indexable;
import io.bas.annotation.Queryable;
import io.bas.engine.model.EsBase;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Indexable(index = "asset-group", label = "Asset group")
public class EsAssetGroup extends EsBase {
  /* Every attribute must be uniq, so prefixed with the entity type! */
  /* Except relationships, they should have same name on every model! */
  @Queryable(label = "asset group name")
  private String name;
}
