package com.dce.clinic.dto;

import com.dce.clinic.domain.AppointmentStatus;
import java.time.Instant;

public class AppointmentResponse {
  private String id;
  private String patientId;
  private String practitionerId;
  private Instant startTime;
  private Instant endTime;
  private AppointmentStatus status;
  private String notes;
  private Instant createdAt;
  private Instant updatedAt;

  public AppointmentResponse() {}

  public AppointmentResponse(
      String id,
      String patientId,
      String practitionerId,
      Instant startTime,
      Instant endTime,
      AppointmentStatus status,
      String notes,
      Instant createdAt,
      Instant updatedAt) {
    this.id = id;
    this.patientId = patientId;
    this.practitionerId = practitionerId;
    this.startTime = startTime;
    this.endTime = endTime;
    this.status = status;
    this.notes = notes;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public String getId() {
    return id;
  }

  public String getPatientId() {
    return patientId;
  }

  public String getPractitionerId() {
    return practitionerId;
  }

  public Instant getStartTime() {
    return startTime;
  }

  public Instant getEndTime() {
    return endTime;
  }

  public AppointmentStatus getStatus() {
    return status;
  }

  public String getNotes() {
    return notes;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public Instant getUpdatedAt() {
    return updatedAt;
  }
}

