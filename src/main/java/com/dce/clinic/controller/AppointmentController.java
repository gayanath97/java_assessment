package com.dce.clinic.controller;

import com.dce.clinic.dto.AppointmentResponse;
import com.dce.clinic.dto.CreateAppointmentRequest;
import com.dce.clinic.dto.UpdateAppointmentNotesRequest;
import com.dce.clinic.mapper.AppointmentMapper;
import com.dce.clinic.service.AppointmentService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
  private final AppointmentService appointmentService;
  private final AppointmentMapper mapper;

  public AppointmentController(AppointmentService appointmentService, AppointmentMapper mapper) {
    this.appointmentService = appointmentService;
    this.mapper = mapper;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public AppointmentResponse create(@Valid @RequestBody CreateAppointmentRequest request) {
    var saved = appointmentService.create(mapper.toNewAppointment(request));
    return mapper.toAppointmentResponse(saved);
  }

  @GetMapping("/{id}")
  public AppointmentResponse getById(@PathVariable String id) {
    return mapper.toAppointmentResponse(appointmentService.getById(id));
  }

  @GetMapping
  public Page<AppointmentResponse> list(
      @RequestParam String practitionerId,
      @RequestParam LocalDate date,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size) {
    Pageable pageable = PageRequest.of(page, size);
    return appointmentService
        .listByPractitionerAndDate(practitionerId, date, pageable)
        .map(mapper::toAppointmentResponse);
  }

  @PatchMapping("/{id}/cancel")
  public AppointmentResponse cancel(@PathVariable String id) {
    return mapper.toAppointmentResponse(appointmentService.cancel(id));
  }

  @PatchMapping("/{id}")
  public AppointmentResponse updateNotes(@PathVariable String id, @Valid @RequestBody UpdateAppointmentNotesRequest body) {
    return mapper.toAppointmentResponse(appointmentService.updateNotes(id, body.getNotes()));
  }
}

