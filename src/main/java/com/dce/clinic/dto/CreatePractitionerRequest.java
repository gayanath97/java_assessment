package com.dce.clinic.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreatePractitionerRequest {
  @NotBlank(message = "registrationNo is required")
  private String registrationNo;

  @NotBlank(message = "specialty is required")
  private String specialty;

  @Valid
  @NotNull(message = "person is required")
  private PractitionerPersonDetailsDto person;

  public CreatePractitionerRequest() {}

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

  public PractitionerPersonDetailsDto getPerson() {
    return person;
  }

  public void setPerson(PractitionerPersonDetailsDto person) {
    this.person = person;
  }
}

