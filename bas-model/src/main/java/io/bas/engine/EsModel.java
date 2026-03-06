package io.bas.engine;

import io.bas.annotation.Indexable;
import io.bas.config.EngineConfig;
import io.bas.engine.model.EsBase;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EsModel<T extends EsBase> {
  private String name;
  private String label;
  private Class<T> model;
  private Handler<T> handler;

  public EsModel(Class<T> model, Handler<T> handler) {
    this.name = model.getAnnotation(Indexable.class).index();
    this.label = model.getAnnotation(Indexable.class).label();
    this.model = model;
    this.handler = handler;
  }

  public String getIndex(EngineConfig engineConfig) {
    return engineConfig.getIndexPrefix() + "_" + this.name;
  }
}
