package io.bas.stix.parsing;

import io.bas.stix.objects.DomainObject;
import io.bas.stix.objects.ObjectBase;
import io.bas.stix.objects.RelationshipObject;
import io.bas.stix.objects.constants.CommonProperties;
import io.bas.stix.objects.constants.ObjectTypes;
import io.bas.stix.types.BaseType;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class ObjectFactory {
  private static final Map<ObjectTypes, Function<Map<String, BaseType<?>>, ObjectBase>>
      constructors = new HashMap<>();

  static {
    constructors.put(ObjectTypes.RELATIONSHIP, RelationshipObject::new);
    constructors.put(ObjectTypes.SIGHTING, RelationshipObject::new);
    constructors.put(ObjectTypes.ATTACK_PATTERN, DomainObject::new);
    constructors.put(ObjectTypes.VULNERABILITY, DomainObject::new);
    constructors.put(ObjectTypes.SECURITY_COVERAGE, DomainObject::new);
    constructors.put(ObjectTypes.IDENTITY, DomainObject::new);
    constructors.put(ObjectTypes.INDICATOR, DomainObject::new);
    constructors.put(ObjectTypes.DEFAULT, DomainObject::new);
  }

  public static ObjectBase instantiateFromProps(Map<String, BaseType<?>> props)
      throws ParsingException {
    if (!props.containsKey(CommonProperties.TYPE.toString())) {
      throw new ParsingException("Node found without type property");
    }
    String type = (String) props.get(CommonProperties.TYPE.toString()).getValue();
    Function<Map<String, BaseType<?>>, ObjectBase> ctor =
        constructors.get(ObjectTypes.fromString(type));
    return ctor.apply(props);
  }
}
