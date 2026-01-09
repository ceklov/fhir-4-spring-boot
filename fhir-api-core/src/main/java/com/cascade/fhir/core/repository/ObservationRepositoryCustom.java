package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.ObservationEntity;

import java.util.List;
import java.util.Map;

public interface ObservationRepositoryCustom {

    List<ObservationEntity> findByParams(Map<String, String> params);
}
