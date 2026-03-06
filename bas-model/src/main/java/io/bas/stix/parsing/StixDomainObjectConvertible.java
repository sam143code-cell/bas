package io.bas.stix.parsing;

import io.bas.stix.objects.DomainObject;

public interface StixDomainObjectConvertible {
  DomainObject toStixDomainObject();
}
