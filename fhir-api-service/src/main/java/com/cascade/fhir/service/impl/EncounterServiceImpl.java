package com.cascade.fhir.service.impl;

import ca.uhn.fhir.parser.IParser;
import ca.uhn.fhir.validation.FhirValidator;
import com.cascade.fhir.core.entity.EncounterEntity;
import com.cascade.fhir.core.repository.EncounterRepository;
import org.hl7.fhir.r4.model.Encounter;
import org.hl7.fhir.r4.model.ResourceType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EncounterServiceImpl extends ResourceServiceImpl<Encounter, EncounterEntity> {

    private final EncounterRepository encounterRepository;

    public EncounterServiceImpl(EncounterRepository repository, IParser fhirJsonParser, FhirValidator fhirValidator) {
        super(repository, fhirJsonParser, fhirValidator);
        this.encounterRepository = repository;
    }

    @Override
    public List<Encounter> search(Map<String, String> params) {
        return encounterRepository.findByParams(params).stream()
                .map(this::toResource)
                .collect(Collectors.toList());
    }

    @Override
    protected Class<Encounter> getResourceClass() {
        return Encounter.class;
    }

    @Override
    protected ResourceType getResourceType() {
        return ResourceType.Encounter;
    }

    @Override
    protected EncounterEntity newEntity() {
        return new EncounterEntity();
    }
}
