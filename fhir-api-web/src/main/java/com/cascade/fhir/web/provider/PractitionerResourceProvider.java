package com.cascade.fhir.web.provider;

import ca.uhn.fhir.rest.annotation.Create;
import ca.uhn.fhir.rest.annotation.IdParam;
import ca.uhn.fhir.rest.annotation.Read;
import ca.uhn.fhir.rest.annotation.ResourceParam;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.server.IResourceProvider;
import com.cascade.fhir.service.ResourceService;
import org.hl7.fhir.r4.model.IdType;
import org.hl7.fhir.r4.model.Practitioner;
import org.springframework.stereotype.Component;

@Component
public class PractitionerResourceProvider implements IResourceProvider {

    private final ResourceService<Practitioner> practitionerService;

    public PractitionerResourceProvider(ResourceService<Practitioner> practitionerService) {
        this.practitionerService = practitionerService;
    }

    @Override
    public Class<Practitioner> getResourceType() {
        return Practitioner.class;
    }

    @Create
    public MethodOutcome create(@ResourceParam Practitioner practitioner) {
        Practitioner createdPractitioner = practitionerService.create(practitioner);
        return new MethodOutcome(new IdType("Practitioner", createdPractitioner.getIdElement().getIdPart(), createdPractitioner.getMeta().getVersionId()));
    }

    @Read
    public Practitioner read(@IdParam IdType id) {
        return practitionerService.read(id);
    }
}
