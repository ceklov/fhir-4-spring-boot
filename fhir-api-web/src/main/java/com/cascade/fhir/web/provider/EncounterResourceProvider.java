package com.cascade.fhir.web.provider;

import ca.uhn.fhir.rest.annotation.Create;
import ca.uhn.fhir.rest.annotation.IdParam;
import ca.uhn.fhir.rest.annotation.Read;
import ca.uhn.fhir.rest.annotation.ResourceParam;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.server.IResourceProvider;
import com.cascade.fhir.service.ResourceService;
import org.hl7.fhir.r4.model.Encounter;
import org.hl7.fhir.r4.model.IdType;
import org.springframework.stereotype.Component;

@Component
public class EncounterResourceProvider implements IResourceProvider {

    private final ResourceService<Encounter> encounterService;

    public EncounterResourceProvider(ResourceService<Encounter> encounterService) {
        this.encounterService = encounterService;
    }

    @Override
    public Class<Encounter> getResourceType() {
        return Encounter.class;
    }

    @Create
    public MethodOutcome create(@ResourceParam Encounter encounter) {
        Encounter createdEncounter = encounterService.create(encounter);
        return new MethodOutcome(new IdType("Encounter", createdEncounter.getIdElement().getIdPart(), createdEncounter.getMeta().getVersionId()));
    }

    @Read
    public Encounter read(@IdParam IdType id) {
        return encounterService.read(id);
    }
}
