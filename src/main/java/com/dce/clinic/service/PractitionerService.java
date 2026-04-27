package com.dce.clinic.service;

import com.dce.clinic.domain.PractitionerDocument;
import com.dce.clinic.exception.NotFoundException;
import com.dce.clinic.repository.PractitionerRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PractitionerService {
  private final PractitionerRepository practitionerRepository;

  public PractitionerService(PractitionerRepository practitionerRepository) {
    this.practitionerRepository = practitionerRepository;
  }

  public PractitionerDocument create(PractitionerDocument doc) {
    return practitionerRepository.save(doc);
  }

  public PractitionerDocument getById(String id) {
    return practitionerRepository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("Practitioner not found: " + id));
  }

  public List<PractitionerDocument> list() {
    return practitionerRepository.findAll();
  }

  public boolean existsById(String id) {
    return practitionerRepository.existsById(id);
  }
}

