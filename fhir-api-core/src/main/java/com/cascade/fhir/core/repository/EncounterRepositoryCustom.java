package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.EncounterEntity;

import java.util.List;
import java.util.Map;

public interface EncounterRepositoryCustom {

    List<EncounterEntity> findByParams(Map<String, String> params);
}
