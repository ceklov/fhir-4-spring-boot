package com.cascade.fhir.core.repository;

import com.cascade.fhir.core.entity.PatientEntity;

import java.util.List;
import java.util.Map;

public interface PatientRepositoryCustom {

    List<PatientEntity> findByParams(Map<String, String> params);
}
