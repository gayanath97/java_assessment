package com.dce.clinic.controller;

import com.dce.clinic.dto.CreatePractitionerRequest;
import com.dce.clinic.dto.PractitionerResponse;
import com.dce.clinic.mapper.DomainMapper;
import com.dce.clinic.service.PractitionerService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/practitioners")
public class PractitionerController {
  private final PractitionerService practitionerService;
  private final DomainMapper mapper;

  public PractitionerController(PractitionerService practitionerService, DomainMapper mapper) {
    this.practitionerService = practitionerService;
    this.mapper = mapper;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public PractitionerResponse create(@Valid @RequestBody CreatePractitionerRequest request) {
    var saved = practitionerService.create(mapper.toPractitionerDocument(request));
    return mapper.toPractitionerResponse(saved);
  }

  @GetMapping("/{id}")
  public PractitionerResponse getById(@PathVariable String id) {
    return mapper.toPractitionerResponse(practitionerService.getById(id));
  }

  @GetMapping
  public List<PractitionerResponse> list() {
    return practitionerService.list().stream().map(mapper::toPractitionerResponse).toList();
  }
}

