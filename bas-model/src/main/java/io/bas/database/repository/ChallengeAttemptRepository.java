package io.bas.database.repository;

import io.bas.database.model.ChallengeAttempt;
import io.bas.database.model.ChallengeAttemptId;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChallengeAttemptRepository
    extends CrudRepository<ChallengeAttempt, ChallengeAttemptId>,
        JpaSpecificationExecutor<ChallengeAttempt> {}
