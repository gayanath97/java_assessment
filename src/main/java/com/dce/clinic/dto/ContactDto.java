package com.dce.clinic.dto;

import jakarta.validation.constraints.Email;

public class ContactDto {
  @Email(message = "contact.email must be a valid email")
  private String email;

  private String phone;

  public ContactDto() {}

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }
}

