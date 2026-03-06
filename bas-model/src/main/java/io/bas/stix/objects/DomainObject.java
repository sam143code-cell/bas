package io.bas.stix.objects;

import io.bas.stix.types.BaseType;
import java.util.Map;

public class DomainObject extends ObjectBase {
  public DomainObject(Map<String, BaseType<?>> properties) {
    super(properties);
  }
}
