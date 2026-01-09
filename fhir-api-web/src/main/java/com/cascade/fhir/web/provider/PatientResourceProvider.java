package com.cascade.fhir.web.provider;

import ca.uhn.fhir.rest.annotation.Create;
import ca.uhn.fhir.rest.annotation.IdParam;
import ca.uhn.fhir.rest.annotation.Read;
import ca.uhn.fhir.rest.annotation.ResourceParam;
import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.server.IResourceProvider;
import com.cascade.fhir.service.ResourceService;
import org.hl7.fhir.r4.model.IdType;
import org.hl7.fhir.r4.model.Patient;
import org.springframework.stereotype.Component;

@Component
public class PatientResourceProvider implements IResourceProvider {

    private final ResourceService<Patient> patientService;

    public PatientResourceProvider(ResourceService<Patient> patientService) {
        this.patientService = patientService;
    }

    @Override
    public Class<Patient> getResourceType() {
        return Patient.class;
    }

    @Create
    public MethodOutcome create(@ResourceParam Patient patient) {
        Patient createdPatient = patientService.create(patient);
        return new MethodOutcome(new IdType("Patient", createdPatient.getIdElement().getIdPart(), createdPatient.getMeta().getVersionId()));
    }

    @Read
    public Patient read(@IdParam IdType id) {
        return patientService.read(id);
    }
}
