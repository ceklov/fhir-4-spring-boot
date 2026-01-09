package com.cascade.fhir.web.provider;

import ca.uhn.fhir.rest.annotation.Create;
import ca.uhn.fhir.rest.annotation.IdParam;
import ca.uhn.fhir.rest.annotation.Read;
import ca.uhn.fhir.rest.annotation.ResourceParam;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.server.IResourceProvider;
import com.cascade.fhir.service.ResourceService;
import org.hl7.fhir.r4.model.IdType;
import org.hl7.fhir.r4.model.Observation;
import org.springframework.stereotype.Component;

@Component
public class ObservationResourceProvider implements IResourceProvider {

    private final ResourceService<Observation> observationService;

    public ObservationResourceProvider(ResourceService<Observation> observationService) {
        this.observationService = observationService;
    }

    @Override
    public Class<Observation> getResourceType() {
        return Observation.class;
    }

    @Create
    public MethodOutcome create(@ResourceParam Observation observation) {
        Observation createdObservation = observationService.create(observation);
        return new MethodOutcome(new IdType("Observation", createdObservation.getIdElement().getIdPart(), createdObservation.getMeta().getVersionId()));
    }

    @Read
    public Observation read(@IdParam IdType id) {
        return observationService.read(id);
    }
}
