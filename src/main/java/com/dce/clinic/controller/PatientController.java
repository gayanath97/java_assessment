package com.dce.clinic.controller;

import com.dce.clinic.dto.CreatePatientRequest;
import com.dce.clinic.dto.PatientResponse;
import com.dce.clinic.mapper.DomainMapper;
import com.dce.clinic.service.PatientService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
  private final PatientService patientService;
  private final DomainMapper mapper;

  public PatientController(PatientService patientService, DomainMapper mapper) {
    this.patientService = patientService;
    this.mapper = mapper;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public PatientResponse create(@Valid @RequestBody CreatePatientRequest request) {
    var saved = patientService.create(mapper.toPatientDocument(request));
    return mapper.toPatientResponse(saved);
  }

  @GetMapping("/{id}")
  public PatientResponse getById(@PathVariable String id) {
    return mapper.toPatientResponse(patientService.getById(id));
  }

  @GetMapping
  public List<PatientResponse> search(
      @RequestParam(required = false) String nationalId, @RequestParam(required = false) String name) {
    return patientService.search(nationalId, name).stream().map(mapper::toPatientResponse).toList();
  }
}

