package com.cascade.fhir.service.impl;

import ca.uhn.fhir.parser.IParser;
import ca.uhn.fhir.validation.FhirValidator;
import com.cascade.fhir.core.entity.ObservationEntity;
import com.cascade.fhir.core.repository.ObservationRepository;
import org.hl7.fhir.r4.model.Observation;
import org.hl7.fhir.r4.model.ResourceType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ObservationServiceImpl extends ResourceServiceImpl<Observation, ObservationEntity> {

    private final ObservationRepository observationRepository;

    public ObservationServiceImpl(ObservationRepository repository, IParser fhirJsonParser, FhirValidator fhirValidator) {
        super(repository, fhirJsonParser, fhirValidator);
        this.observationRepository = repository;
    }

    @Override
    public List<Observation> search(Map<String, String> params) {
        return observationRepository.findByParams(params).stream()
                .map(this::toResource)
                .collect(Collectors.toList());
    }

    @Override
    protected Class<Observation> getResourceClass() {
        return Observation.class;
    }

    @Override
    protected ResourceType getResourceType() {
        return ResourceType.Observation;
    }

    @Override
    protected ObservationEntity newEntity() {
        return new ObservationEntity();
    }
}
