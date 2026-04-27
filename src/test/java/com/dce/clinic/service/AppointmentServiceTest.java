package com.dce.clinic.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.dce.clinic.domain.AppointmentDocument;
import com.dce.clinic.domain.AppointmentStatus;
import com.dce.clinic.exception.ConflictException;
import com.dce.clinic.notification.NotificationService;
import com.dce.clinic.repository.AppointmentRepository;
import com.dce.clinic.repository.PatientRepository;
import com.dce.clinic.repository.PractitionerRepository;
import java.time.Instant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class AppointmentServiceTest {
  @Mock private AppointmentRepository appointmentRepository;
  @Mock private PatientRepository patientRepository;
  @Mock private PractitionerRepository practitionerRepository;
  @Mock private NotificationService notificationService;

  private AppointmentService service;

  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
    service = new AppointmentService(appointmentRepository, patientRepository, practitionerRepository, notificationService);
  }

  @Test
  void create_rejectsOverlappingAppointment() {
    var appt = new AppointmentDocument();
    appt.setPatientId("p1");
    appt.setPractitionerId("d1");
    appt.setStartTime(Instant.parse("2026-04-27T10:00:00Z"));
    appt.setEndTime(Instant.parse("2026-04-27T10:30:00Z"));

    when(patientRepository.existsById("p1")).thenReturn(true);
    when(practitionerRepository.existsById("d1")).thenReturn(true);
    when(appointmentRepository.existsBookedOverlap(eq("d1"), any(), any())).thenReturn(true);

    assertThrows(ConflictException.class, () -> service.create(appt));
    verify(appointmentRepository, never()).save(any());
    verify(notificationService, never()).send(any());
  }

  @Test
  void create_allowsNonOverlappingAppointment() {
    var appt = new AppointmentDocument();
    appt.setPatientId("p1");
    appt.setPractitionerId("d1");
    appt.setStartTime(Instant.parse("2026-04-27T11:00:00Z"));
    appt.setEndTime(Instant.parse("2026-04-27T11:30:00Z"));

    when(patientRepository.existsById("p1")).thenReturn(true);
    when(practitionerRepository.existsById("d1")).thenReturn(true);
    when(appointmentRepository.existsBookedOverlap(eq("d1"), any(), any())).thenReturn(false);

    var saved = new AppointmentDocument();
    saved.setId("a1");
    saved.setPatientId("p1");
    saved.setPractitionerId("d1");
    saved.setStartTime(appt.getStartTime());
    saved.setEndTime(appt.getEndTime());
    saved.setStatus(AppointmentStatus.BOOKED);
    when(appointmentRepository.save(any())).thenReturn(saved);
    when(patientRepository.findById("p1")).thenReturn(java.util.Optional.empty());

    var result = service.create(appt);
    assertNotNull(result);
    assertEquals("a1", result.getId());

    ArgumentCaptor<AppointmentDocument> captor = ArgumentCaptor.forClass(AppointmentDocument.class);
    verify(appointmentRepository).save(captor.capture());
    assertEquals(AppointmentStatus.BOOKED, captor.getValue().getStatus());
  }

  @Test
  void create_happyPath_sendsNotification() {
    var appt = new AppointmentDocument();
    appt.setPatientId("p1");
    appt.setPractitionerId("d1");
    appt.setStartTime(Instant.parse("2026-04-27T12:00:00Z"));
    appt.setEndTime(Instant.parse("2026-04-27T12:30:00Z"));

    when(patientRepository.existsById("p1")).thenReturn(true);
    when(practitionerRepository.existsById("d1")).thenReturn(true);
    when(appointmentRepository.existsBookedOverlap(eq("d1"), any(), any())).thenReturn(false);

    var saved = new AppointmentDocument();
    saved.setId("a2");
    saved.setPatientId("p1");
    saved.setPractitionerId("d1");
    saved.setStartTime(appt.getStartTime());
    saved.setEndTime(appt.getEndTime());
    saved.setStatus(AppointmentStatus.BOOKED);
    when(appointmentRepository.save(any())).thenReturn(saved);
    when(patientRepository.findById("p1")).thenReturn(java.util.Optional.empty());

    service.create(appt);

    verify(notificationService).send(any());
  }
}

