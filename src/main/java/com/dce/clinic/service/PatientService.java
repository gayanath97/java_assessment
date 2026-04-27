package com.dce.clinic.service;

import com.dce.clinic.domain.PatientDocument;
import com.dce.clinic.exception.NotFoundException;
import com.dce.clinic.repository.PatientRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PatientService {
  private final PatientRepository patientRepository;

  public PatientService(PatientRepository patientRepository) {
    this.patientRepository = patientRepository;
  }

  public PatientDocument create(PatientDocument doc) {
    return patientRepository.save(doc);
  }

  public PatientDocument getById(String id) {
    return patientRepository
        .findById(id)
        .orElseThrow(() -> new NotFoundException("Patient not found: " + id));
  }

  public List<PatientDocument> search(String nationalId, String name) {
    if (nationalId != null && !nationalId.isBlank()) {
      return patientRepository.findByNationalId(nationalId).map(List::of).orElseGet(List::of);
    }
    if (name != null && !name.isBlank()) {
      return patientRepository.findByPersonFullNameContainingIgnoreCase(name);
    }
    return List.of();
  }

  public boolean existsById(String id) {
    return patientRepository.existsById(id);
  }
}

