package io.bas.database.repository;

import io.bas.database.model.RuleAttribute;
import java.util.UUID;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RuleAttributeRepository extends CrudRepository<RuleAttribute, UUID> {}
