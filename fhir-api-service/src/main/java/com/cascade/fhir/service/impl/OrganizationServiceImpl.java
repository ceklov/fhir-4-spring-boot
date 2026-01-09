package com.cascade.fhir.service.impl;

import ca.uhn.fhir.parser.IParser;
import ca.uhn.fhir.validation.FhirValidator;
import com.cascade.fhir.core.entity.OrganizationEntity;
import com.cascade.fhir.core.repository.OrganizationRepository;
import org.hl7.fhir.r4.model.Organization;
import org.hl7.fhir.r4.model.ResourceType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrganizationServiceImpl extends ResourceServiceImpl<Organization, OrganizationEntity> {

    public OrganizationServiceImpl(OrganizationRepository repository, IParser fhirJsonParser, FhirValidator fhirValidator) {
        super(repository, fhirJsonParser, fhirValidator);
    }

    @Override
    public List<Organization> search(Map<String, String> params) {
        // No search parameters supported for Organization, returning all resources.
        return super.repository.findAll().stream().map(this::toResource).collect(Collectors.toList());
    }

    @Override
    protected Class<Organization> getResourceClass() {
        return Organization.class;
    }

    @Override
    protected ResourceType getResourceType() {
        return ResourceType.Organization;
    }

    @Override
    protected OrganizationEntity newEntity() {
        return new OrganizationEntity();
    }
}
