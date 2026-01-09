package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.ObservationEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface ObservationRepository extends ResourceRepository<ObservationEntity>, ObservationRepositoryCustom {
}
