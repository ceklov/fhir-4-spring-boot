package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.EncounterEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface EncounterRepository extends ResourceRepository<EncounterEntity>, EncounterRepositoryCustom {
}
