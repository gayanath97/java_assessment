package com.dce.clinic.service;

import com.dce.clinic.domain.AppointmentDocument;
import com.dce.clinic.domain.AppointmentStatus;
import com.dce.clinic.domain.PatientDocument;
import com.dce.clinic.exception.BadRequestException;
import com.dce.clinic.exception.ConflictException;
import com.dce.clinic.exception.NotFoundException;
import com.dce.clinic.notification.NotificationChannel;
import com.dce.clinic.notification.NotificationMessage;
import com.dce.clinic.notification.NotificationService;
import com.dce.clinic.repository.AppointmentRepository;
import com.dce.clinic.repository.PatientRepository;
import com.dce.clinic.repository.PractitionerRepository;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {
  private final AppointmentRepository appointmentRepository;
  private final PatientRepository patientRepository;
  private final PractitionerRepository practitionerRepository;
  private final NotificationService notificationService;

  public AppointmentService(
      AppointmentRepository appointmentRepository,
      PatientRepository patientRepository,
      PractitionerRepository practitionerRepository,
      NotificationService notificationService) {
    this.appointmentRepository = appointmentRepository;
    this.patientRepository = patientRepository;
    this.practitionerRepository = practitionerRepository;
    this.notificationService = notificationService;
  }

  public AppointmentDocument create(AppointmentDocument newAppointment) {
    validateTimeWindow(newAppointment.getStartTime(), newAppointment.getEndTime());

    if (!patientRepository.existsById(newAppointment.getPatientId())) {
      throw new NotFoundException("Patient not found: " + newAppointment.getPatientId());
    }
    if (!practitionerRepository.existsById(newAppointment.getPractitionerId())) {
      throw new NotFoundException("Practitioner not found: " + newAppointment.getPractitionerId());
    }

    boolean overlaps =
        appointmentRepository.existsBookedOverlap(
            newAppointment.getPractitionerId(), newAppointment.getStartTime(), newAppointment.getEndTime());
    if (overlaps) {
      throw new ConflictException("Practitioner already has an overlapping appointment");
    }

    newAppointment.setStatus(AppointmentStatus.BOOKED);
    var saved = appointmentRepository.save(newAppointment);

    notifyPatient(saved, "Appointment booked: " + saved.getId());
    return saved;
  }

  public AppointmentDocument getById(String id) {
    return appointmentRepository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("Appointment not found: " + id));
  }

  public Page<AppointmentDocument> listByPractitionerAndDate(String practitionerId, LocalDate date, Pageable pageable) {
    if (!practitionerRepository.existsById(practitionerId)) {
      throw new NotFoundException("Practitioner not found: " + practitionerId);
    }
    try {
      Instant startInclusive = date.atStartOfDay(ZoneOffset.UTC).toInstant();
      Instant endExclusive = date.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();
      Page<AppointmentDocument> res = appointmentRepository.findByPractitionerIdAndStartTimeGreaterThanEqualAndStartTimeLessThan(
              practitionerId, startInclusive, endExclusive, pageable);
      return res;
    }catch (Exception e){
      System.out.println(e.getMessage());
      return null;
    }
  }

  public AppointmentDocument cancel(String id) {
    var appt = getById(id);
    if (appt.getStatus() != AppointmentStatus.BOOKED) {
      throw new ConflictException("Appointment can only be cancelled when status is BOOKED");
    }
    appt.setStatus(AppointmentStatus.CANCELLED);
    var saved = appointmentRepository.save(appt);
    notifyPatient(saved, "Appointment cancelled: " + saved.getId());
    return saved;
  }

  public AppointmentDocument updateNotes(String id, String notes) {
    var appt = getById(id);
    appt.setNotes(notes);
    var saved = appointmentRepository.save(appt);
    notifyPatient(saved, "Appointment updated: " + saved.getId());
    return saved;
  }

  private void validateTimeWindow(Instant start, Instant end) {
    if (start == null || end == null) {
      return;
    }
    if (!end.isAfter(start)) {
      throw new BadRequestException("endTime must be after startTime");
    }
  }

  private void notifyPatient(AppointmentDocument appointment, String message) {
    PatientDocument patient =
        patientRepository
            .findById(appointment.getPatientId())
            .orElse(null);

    NotificationChannel channel = NotificationChannel.CONSOLE;
    String recipient = "patientId=" + appointment.getPatientId();

    if (patient != null
        && patient.getPerson() != null
        && patient.getPerson().getContact() != null) {
      var contact = patient.getPerson().getContact();
      if (contact.getEmail() != null && !contact.getEmail().isBlank()) {
        channel = NotificationChannel.EMAIL;
        recipient = contact.getEmail();
      } else if (contact.getPhone() != null && !contact.getPhone().isBlank()) {
        channel = NotificationChannel.SMS;
        recipient = contact.getPhone();
      }
    }

    notificationService.send(new NotificationMessage(channel, recipient, message));
  }
}

