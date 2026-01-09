package com.cascade.fhir.core.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "encounter")
public class EncounterEntity extends ResourceEntity {
}
