package com.dce.clinic.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("practitioners")
public class PractitionerDocument {
  @Id
  private String id;

  @Indexed(unique = true)
  private String registrationNo;

  private String specialty;

  private PersonDetails person;

  public PractitionerDocument() {}

  public PractitionerDocument(String id, String registrationNo, String specialty, PersonDetails person) {
    this.id = id;
    this.registrationNo = registrationNo;
    this.specialty = specialty;
    this.person = person;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getRegistrationNo() {
    return registrationNo;
  }

  public void setRegistrationNo(String registrationNo) {
    this.registrationNo = registrationNo;
  }

  public String getSpecialty() {
    return specialty;
  }

  public void setSpecialty(String specialty) {
    this.specialty = specialty;
  }

  public PersonDetails getPerson() {
    return person;
  }

  public void setPerson(PersonDetails person) {
    this.person = person;
  }
}

