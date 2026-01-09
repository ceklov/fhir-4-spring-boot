package com.cascade.fhir.web.provider;

import ca.uhn.fhir.rest.annotation.Create;
import ca.uhn.fhir.rest.annotation.IdParam;
import ca.uhn.fhir.rest.annotation.Read;
import ca.uhn.fhir.rest.annotation.ResourceParam;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.server.IResourceProvider;
import com.cascade.fhir.service.ResourceService;
import org.hl7.fhir.r4.model.IdType;
import org.hl7.fhir.r4.model.Organization;
import org.springframework.stereotype.Component;

@Component
public class OrganizationResourceProvider implements IResourceProvider {

    private final ResourceService<Organization> organizationService;

    public OrganizationResourceProvider(ResourceService<Organization> organizationService) {
        this.organizationService = organizationService;
    }

    @Override
    public Class<Organization> getResourceType() {
        return Organization.class;
    }

    @Create
    public MethodOutcome create(@ResourceParam Organization organization) {
        Organization createdOrganization = organizationService.create(organization);
        return new MethodOutcome(new IdType("Organization", createdOrganization.getIdElement().getIdPart(), createdOrganization.getMeta().getVersionId()));
    }

    @Read
    public Organization read(@IdParam IdType id) {
        return organizationService.read(id);
    }
}
