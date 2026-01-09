package com.cascade.fhir.core.repository.impl;

import com.cascade.fhir.core.entity.EncounterEntity;
import com.cascade.fhir.core.repository.EncounterRepositoryCustom;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EncounterRepositoryImpl implements EncounterRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<EncounterEntity> findByParams(Map<String, String> params) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<EncounterEntity> cq = cb.createQuery(EncounterEntity.class);
        Root<EncounterEntity> encounter = cq.from(EncounterEntity.class);
        List<Predicate> predicates = new ArrayList<>();

        if (params.containsKey("subject")) {
            predicates.add(cb.equal(cb.function("JSON_VALUE", String.class, encounter.get("content"), cb.literal("$.subject.reference")), params.get("subject")));
        }

        if (params.containsKey("date")) {
            // This is a simplified date search. A production implementation would need more robust date handling.
            String date = params.get("date") + "%";
            predicates.add(cb.like(cb.function("JSON_VALUE", String.class, encounter.get("content"), cb.literal("$.period.start")), date));
        }

        cq.where(cb.and(predicates.toArray(new Predicate[0])));

        return em.createQuery(cq).getResultList();
    }
}
