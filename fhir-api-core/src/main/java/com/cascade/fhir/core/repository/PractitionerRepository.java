package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.PractitionerEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface PractitionerRepository extends ResourceRepository<PractitionerEntity> {
}
