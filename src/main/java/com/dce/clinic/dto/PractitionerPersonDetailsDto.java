package com.dce.clinic.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class PractitionerPersonDetailsDto {
  @NotBlank(message = "fullName is required")
  @Size(min = 3, message = "fullName must be at least 3 characters")
  private String fullName;

  private LocalDate dateOfBirth;

  @Valid
  private ContactDto contact;

  public PractitionerPersonDetailsDto() {}

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public LocalDate getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(LocalDate dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public ContactDto getContact() {
    return contact;
  }

  public void setContact(ContactDto contact) {
    this.contact = contact;
  }
}

