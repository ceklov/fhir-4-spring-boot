package com.cascade.fhir.service.exception;

import org.hl7.fhir.r4.model.OperationOutcome;

public class InvalidRequestException extends RuntimeException {

    private final OperationOutcome operationOutcome;

    public InvalidRequestException(String message, OperationOutcome operationOutcome) {
        super(message);
        this.operationOutcome = operationOutcome;
    }

    public OperationOutcome getOperationOutcome() {
        return operationOutcome;
    }
}
