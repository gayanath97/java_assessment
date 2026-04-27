package com.dce.clinic.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("patients")
public class PatientDocument {
  @Id
  private String id;

  @Indexed(unique = true)
  private String nationalId;

  private PersonDetails person;

  public PatientDocument() {}

  public PatientDocument(String id, String nationalId, PersonDetails person) {
    this.id = id;
    this.nationalId = nationalId;
    this.person = person;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getNationalId() {
    return nationalId;
  }

  public void setNationalId(String nationalId) {
    this.nationalId = nationalId;
  }

  public PersonDetails getPerson() {
    return person;
  }

  public void setPerson(PersonDetails person) {
    this.person = person;
  }
}

