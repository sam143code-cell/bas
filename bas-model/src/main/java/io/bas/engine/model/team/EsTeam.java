package io.bas.engine.model.team;

import io.bas.annotation.Indexable;
import io.bas.annotation.Queryable;
import io.bas.engine.model.EsBase;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Indexable(index = "team", label = "Team")
public class EsTeam extends EsBase {
  /* Every attribute must be uniq, so prefixed with the entity type! */
  /* Except relationships, they should have same name on every model! */
  @Queryable(label = "team name")
  private String name;
}
