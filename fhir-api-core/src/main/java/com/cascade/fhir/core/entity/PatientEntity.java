package com.cascade.fhir.core.entity;

import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "patient")
public class PatientEntity extends ResourceEntity {
}
