package io.bas.engine.model.securitydomain;

import io.bas.annotation.EsQueryable;
import io.bas.annotation.Indexable;
import io.bas.annotation.Queryable;
import io.bas.engine.model.EsBase;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Indexable(index = "domain", label = "Domain")
public class EsSecurityDomain extends EsBase {

  @Queryable(label = "domain color", filterable = true)
  @EsQueryable(keyword = true)
  private String domain_color;
}
