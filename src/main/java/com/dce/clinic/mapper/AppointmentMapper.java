package com.dce.clinic.mapper;

import com.dce.clinic.domain.AppointmentDocument;
import com.dce.clinic.domain.AppointmentStatus;
import com.dce.clinic.dto.AppointmentResponse;
import com.dce.clinic.dto.CreateAppointmentRequest;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {
  public AppointmentDocument toNewAppointment(CreateAppointmentRequest request) {
    var doc = new AppointmentDocument();
    doc.setPatientId(request.getPatientId());
    doc.setPractitionerId(request.getPractitionerId());
    doc.setStartTime(request.getStartTime());
    doc.setEndTime(request.getEndTime());
    doc.setNotes(request.getNotes());
    doc.setStatus(AppointmentStatus.BOOKED);
    return doc;
  }

  public AppointmentResponse toAppointmentResponse(AppointmentDocument doc) {
    return new AppointmentResponse(
        doc.getId(),
        doc.getPatientId(),
        doc.getPractitionerId(),
        doc.getStartTime(),
        doc.getEndTime(),
        doc.getStatus(),
        doc.getNotes(),
        doc.getCreatedAt(),
        doc.getUpdatedAt());
  }
}

