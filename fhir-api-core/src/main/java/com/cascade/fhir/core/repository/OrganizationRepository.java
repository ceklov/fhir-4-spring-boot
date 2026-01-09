package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.OrganizationEntity;
import org.springframework.stereotype.Repository;

@Repository
public interface OrganizationRepository extends ResourceRepository<OrganizationEntity> {
}
