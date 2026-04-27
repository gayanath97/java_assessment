package com.dce.clinic.domain;

import java.time.LocalDate;

public class PersonDetails {
  private String fullName;
  private LocalDate dateOfBirth;
  private ContactDetails contact;

  public PersonDetails() {}

  public PersonDetails(String fullName, LocalDate dateOfBirth, ContactDetails contact) {
    this.fullName = fullName;
    this.dateOfBirth = dateOfBirth;
    this.contact = contact;
  }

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

  public ContactDetails getContact() {
    return contact;
  }

  public void setContact(ContactDetails contact) {
    this.contact = contact;
  }
}

