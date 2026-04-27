package com.dce.clinic.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class PersonDetailsDto {
  @NotBlank(message = "fullName is required")
  @Size(min = 3, message = "fullName must be at least 3 characters")
  private String fullName;

  @NotNull(message = "dateOfBirth is required")
  private LocalDate dateOfBirth;

  @Valid
  private ContactDto contact;

  public PersonDetailsDto() {}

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

