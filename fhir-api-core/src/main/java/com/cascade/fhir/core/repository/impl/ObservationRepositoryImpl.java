package com.cascade.fhir.core.repository.impl;

import com.cascade.fhir.core.entity.ObservationEntity;
import com.cascade.fhir.core.repository.ObservationRepositoryCustom;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ObservationRepositoryImpl implements ObservationRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<ObservationEntity> findByParams(Map<String, String> params) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<ObservationEntity> cq = cb.createQuery(ObservationEntity.class);
        Root<ObservationEntity> observation = cq.from(ObservationEntity.class);
        List<Predicate> predicates = new ArrayList<>();

        if (params.containsKey("code")) {
            predicates.add(cb.equal(cb.function("JSON_VALUE", String.class, observation.get("content"), cb.literal("$.code.coding[0].code")), params.get("code")));
        }

        if (params.containsKey("subject")) {
            predicates.add(cb.equal(cb.function("JSON_VALUE", String.class, observation.get("content"), cb.literal("$.subject.reference")), params.get("subject")));
        }

        if (params.containsKey("date")) {
            // This is a simplified date search. A production implementation would need more robust date handling.
            String date = params.get("date") + "%";
            predicates.add(cb.like(cb.function("JSON_VALUE", String.class, observation.get("content"), cb.literal("$.effectiveDateTime")), date));
        }

        cq.where(cb.and(predicates.toArray(new Predicate[0])));

        return em.createQuery(cq).getResultList();
    }
}
