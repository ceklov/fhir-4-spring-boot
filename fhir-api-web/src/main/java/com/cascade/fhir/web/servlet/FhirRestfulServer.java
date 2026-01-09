package com.cascade.fhir.web.servlet;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.rest.server.IResourceProvider;
import ca.uhn.fhir.rest.server.RestfulServer;
import com.cascade.fhir.web.provider.EncounterResourceProvider;
import com.cascade.fhir.web.provider.ObservationResourceProvider;
import com.cascade.fhir.web.provider.OrganizationResourceProvider;
import com.cascade.fhir.web.provider.PatientResourceProvider;
import com.cascade.fhir.web.provider.PractitionerResourceProvider;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import java.util.ArrayList;
import java.util.List;

@Component
public class FhirRestfulServer extends RestfulServer {

    private final PatientResourceProvider patientResourceProvider;
    private final EncounterResourceProvider encounterResourceProvider;
    private final ObservationResourceProvider observationResourceProvider;
    private final OrganizationResourceProvider organizationResourceProvider;
    private final PractitionerResourceProvider practitionerResourceProvider;


    public FhirRestfulServer(PatientResourceProvider patientResourceProvider,
                             EncounterResourceProvider encounterResourceProvider,
                             ObservationResourceProvider observationResourceProvider,
                             OrganizationResourceProvider organizationResourceProvider,
                             PractitionerResourceProvider practitionerResourceProvider) {
        super(FhirContext.forR4());
        this.patientResourceProvider = patientResourceProvider;
        this.encounterResourceProvider = encounterResourceProvider;
        this.observationResourceProvider = observationResourceProvider;
        this.organizationResourceProvider = organizationResourceProvider;
        this.practitionerResourceProvider = practitionerResourceProvider;
    }

    @Override
    protected void initialize() throws ServletException {
        super.initialize();
        List<IResourceProvider> resourceProviders = new ArrayList<>();
        resourceProviders.add(patientResourceProvider);
        resourceProviders.add(encounterResourceProvider);
        resourceProviders.add(observationResourceProvider);
        resourceProviders.add(organizationResourceProvider);
        resourceProviders.add(practitionerResourceProvider);
        setResourceProviders(resourceProviders);
    }
}
