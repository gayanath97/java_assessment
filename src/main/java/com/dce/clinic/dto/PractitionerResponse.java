package com.dce.clinic.dto;

import java.time.LocalDate;

public class PractitionerResponse {
  private String id;
  private String registrationNo;
  private String specialty;
  private String fullName;
  private LocalDate dateOfBirth;
  private ContactDto contact;

  public PractitionerResponse() {}

  public PractitionerResponse(
      String id,
      String registrationNo,
      String specialty,
      String fullName,
      LocalDate dateOfBirth,
      ContactDto contact) {
    this.id = id;
    this.registrationNo = registrationNo;
    this.specialty = specialty;
    this.fullName = fullName;
    this.dateOfBirth = dateOfBirth;
    this.contact = contact;
  }

  public String getId() {
    return id;
  }

  public String getRegistrationNo() {
    return registrationNo;
  }

  public String getSpecialty() {
    return specialty;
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

