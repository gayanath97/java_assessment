package com.dce.clinic.dto;

import java.time.LocalDate;

public class PatientResponse {
  private String id;
  private String nationalId;
  private String fullName;
  private LocalDate dateOfBirth;
  private ContactDto contact;

  public PatientResponse() {}

  public PatientResponse(String id, String nationalId, String fullName, LocalDate dateOfBirth, ContactDto contact) {
    this.id = id;
    this.nationalId = nationalId;
    this.fullName = fullName;
    this.dateOfBirth = dateOfBirth;
    this.contact = contact;
  }

  public String getId() {
    return id;
  }

  public String getNationalId() {
    return nationalId;
  }

  public String getFullName() {
    return fullName;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public ContactDto getContact() {
    return contact;
  }
}

