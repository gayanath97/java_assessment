package com.dce.clinic.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateAppointmentNotesRequest {
  @NotBlank(message = "notes is required")
  private String notes;

  public UpdateAppointmentNotesRequest() {}

  public String getNotes() {
    return notes;
  }

  public void setNotes(String notes) {
    this.notes = notes;
  }
}

