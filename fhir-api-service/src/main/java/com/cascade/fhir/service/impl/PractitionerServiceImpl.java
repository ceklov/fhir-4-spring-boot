package com.cascade.fhir.service.impl;

import ca.uhn.fhir.parser.IParser;
import ca.uhn.fhir.validation.FhirValidator;
import com.cascade.fhir.core.entity.PractitionerEntity;
import com.cascade.fhir.core.repository.PractitionerRepository;
import org.hl7.fhir.r4.model.Practitioner;
import org.hl7.fhir.r4.model.ResourceType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PractitionerServiceImpl extends ResourceServiceImpl<Practitioner, PractitionerEntity> {

    public PractitionerServiceImpl(PractitionerRepository repository, IParser fhirJsonParser, FhirValidator fhirValidator) {
        super(repository, fhirJsonParser, fhirValidator);
    }

    @Override
    public List<Practitioner> search(Map<String, String> params) {
        // No search parameters supported for Practitioner, returning all resources.
        return super.repository.findAll().stream().map(this::toResource).collect(Collectors.toList());
    }

    @Override
    protected Class<Practitioner> getResourceClass() {
        return Practitioner.class;
    }

    @Override
    protected ResourceType getResourceType() {
        return ResourceType.Practitioner;
    }

    @Override
    protected PractitionerEntity newEntity() {
        return new PractitionerEntity();
    }
}
