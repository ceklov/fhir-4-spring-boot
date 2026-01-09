package com.cascade.fhir.core.repository.impl;

import com.cascade.fhir.core.entity.PatientEntity;
import com.cascade.fhir.core.repository.PatientRepositoryCustom;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PatientRepositoryImpl implements PatientRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public List<PatientEntity> findByParams(Map<String, String> params) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<PatientEntity> cq = cb.createQuery(PatientEntity.class);
        Root<PatientEntity> patient = cq.from(PatientEntity.class);
        List<Predicate> predicates = new ArrayList<>();

        // NOTE: This is a simplified implementation using H2's JSON_VALUE function.
        // A production implementation would need to be adapted for the target database.

        if (params.containsKey("name")) {
            String name = "%" + params.get("name") + "%";
            Predicate familyMatch = cb.like(cb.lower(cb.function("JSON_VALUE", String.class, patient.get("content"), cb.literal("$.name[0].family"))), name.toLowerCase());
            Predicate givenMatch = cb.like(cb.lower(cb.function("JSON_VALUE", String.class, patient.get("content"), cb.literal("$.name[0].given[0]"))), name.toLowerCase());
            predicates.add(cb.or(familyMatch, givenMatch));
        }

        if (params.containsKey("family")) {
            String family = "%" + params.get("family") + "%";
            predicates.add(cb.like(cb.lower(cb.function("JSON_VALUE", String.class, patient.get("content"), cb.literal("$.name[0].family"))), family.toLowerCase()));
        }

        if (params.containsKey("given")) {
            String given = "%" + params.get("given") + "%";
            predicates.add(cb.like(cb.lower(cb.function("JSON_VALUE", String.class, patient.get("content"), cb.literal("$.name[0].given[0]"))), given.toLowerCase()));
        }

        if (params.containsKey("identifier")) {
            predicates.add(cb.equal(cb.function("JSON_VALUE", String.class, patient.get("content"), cb.literal("$.identifier[0].value")), params.get("identifier")));
        }

        cq.where(cb.and(predicates.toArray(new Predicate[0])));

        return em.createQuery(cq).getResultList();
    }
}
