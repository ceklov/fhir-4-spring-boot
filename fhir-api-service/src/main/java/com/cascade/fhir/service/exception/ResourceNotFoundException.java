package com.cascade.fhir.service.exception;

import org.hl7.fhir.r4.model.IdType;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(IdType id) {
        super("Resource not found: " + id.getValue());
    }
}
