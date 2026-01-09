package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.PatientEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends ResourceRepository<PatientEntity>, PatientRepositoryCustom {
}
