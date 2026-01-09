package com.cascade.fhir.service.impl;

import ca.uhn.fhir.parser.IParser;
import ca.uhn.fhir.validation.FhirValidator;
import ca.uhn.fhir.validation.ValidationResult;
import com.cascade.fhir.core.entity.ResourceEntity;
import com.cascade.fhir.core.repository.ResourceRepository;
import com.cascade.fhir.service.ResourceService;
import com.cascade.fhir.service.exception.InvalidRequestException;
import com.cascade.fhir.service.exception.ResourceNotFoundException;
import org.hl7.fhir.r4.model.IdType;
import org.hl7.fhir.r4.model.OperationOutcome;
import org.hl7.fhir.r4.model.Resource;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

public abstract class ResourceServiceImpl<T extends Resource, E extends ResourceEntity> implements ResourceService<T> {

    protected final ResourceRepository<E> repository;
    private final IParser fhirJsonParser;
    private final FhirValidator fhirValidator;

    public ResourceServiceImpl(ResourceRepository<E> repository, IParser fhirJsonParser, FhirValidator fhirValidator) {
        this.repository = repository;
        this.fhirJsonParser = fhirJsonParser;
        this.fhirValidator = fhirValidator;
    }

    @Override
    @Transactional
    public T create(T resource) {
        validate(resource);
        E entity = toEntity(resource);
        entity = repository.save(entity);
        return resource;
    }

    @Override
    @Transactional
    public T create(String requestBody) {
        T resource = (T) fhirJsonParser.parseResource(getResourceClass(), requestBody);
        return create(resource);
    }

    @Override
    @Transactional(readOnly = true)
    public T read(IdType id) {
        E entity = repository.findById(id.getIdPartAsLong()).orElseThrow(() -> new ResourceNotFoundException(id));
        return toResource(entity);
    }

    @Override
    @Transactional
    public T update(IdType id, T resource) {
        validate(resource);
        E entity = repository.findById(id.getIdPartAsLong()).orElseThrow(() -> new ResourceNotFoundException(id));
        entity.setContent(fhirJsonParser.encodeResourceToString(resource));
        repository.save(entity);
        return resource;
    }

    @Override
    @Transactional
    public void delete(IdType id) {
        E entity = repository.findById(id.getIdPartAsLong()).orElseThrow(() -> new ResourceNotFoundException(id));
        repository.delete(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public abstract List<T> search(Map<String, String> params);

    protected void validate(T resource) {
        ValidationResult result = fhirValidator.validateWithResult(resource);
        if (!result.isSuccessful()) {
            throw new InvalidRequestException("Validation failed", (OperationOutcome) result.toOperationOutcome());
        }
    }

    protected T toResource(E entity) {
        T resource = (T) fhirJsonParser.parseResource(getResourceClass(), entity.getContent());
        resource.setId(new IdType(getResourceType().name(), entity.getId().toString()));
        return resource;
    }

    protected E toEntity(T resource) {
        E entity = newEntity();
        entity.setResourceType(getResourceType().name());
        entity.setContent(fhirJsonParser.encodeResourceToString(resource));
        return entity;
    }

    protected abstract Class<T> getResourceClass();

    protected abstract org.hl7.fhir.r4.model.ResourceType getResourceType();

    protected abstract E newEntity();
}
