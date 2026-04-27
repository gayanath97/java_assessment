package com.dce.clinic.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreatePatientRequest {
  @NotBlank(message = "nationalId is required")
  private String nationalId;

  @Valid
  @NotNull(message = "person is required")
  private PersonDetailsDto person;

  public CreatePatientRequest() {}

  public String getNationalId() {
    return nationalId;
  }

  public void setNationalId(String nationalId) {
    this.nationalId = nationalId;
  }

  public PersonDetailsDto getPerson() {
    return person;
  }

  public void setPerson(PersonDetailsDto person) {
    this.person = person;
  }
}

