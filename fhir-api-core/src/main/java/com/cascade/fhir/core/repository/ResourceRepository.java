package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.ResourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;


@NoRepositoryBean
public interface ResourceRepository<T extends ResourceEntity> extends JpaRepository<T, Long> {

    // This is a placeholder for a generic search method.
    // Specific search implementations will be provided in custom repositories.
    // List<T> searchByParams(Map<String, String> params);
}
