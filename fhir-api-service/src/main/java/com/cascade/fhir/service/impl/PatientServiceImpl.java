package com.cascade.fhir.service.impl;

import ca.uhn.fhir.parser.IParser;
import ca.uhn.fhir.validation.FhirValidator;
import com.cascade.fhir.core.entity.PatientEntity;
import com.cascade.fhir.core.repository.PatientRepository;
import org.hl7.fhir.r4.model.Patient;
import org.hl7.fhir.r4.model.ResourceType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PatientServiceImpl extends ResourceServiceImpl<Patient, PatientEntity> {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository repository, IParser fhirJsonParser, FhirValidator fhirValidator) {
        super(repository, fhirJsonParser, fhirValidator);
        this.patientRepository = repository;
    }

    @Override
    public List<Patient> search(Map<String, String> params) {
        return patientRepository.findByParams(params).stream()
                .map(this::toResource)
                .collect(Collectors.toList());
    }

    @Override
    protected Class<Patient> getResourceClass() {
        return Patient.class;
    }

    @Override
    protected ResourceType getResourceType() {
        return ResourceType.Patient;
    }

    @Override
    protected PatientEntity newEntity() {
        return new PatientEntity();
    }
}
