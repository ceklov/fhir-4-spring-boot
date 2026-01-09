package com.cascade.fhir.service;

import org.hl7.fhir.r4.model.IdType;
import org.hl7.fhir.r4.model.Resource;

import java.util.List;
import java.util.Map;

public interface ResourceService<T extends Resource> {

    T create(T resource);

    T create(String requestBody);

    T read(IdType id);

    T update(IdType id, T resource);

    void delete(IdType id);

    List<T> search(Map<String, String> params);
}
