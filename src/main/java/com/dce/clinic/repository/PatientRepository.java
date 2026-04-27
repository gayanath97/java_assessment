package com.dce.clinic.repository;

import com.dce.clinic.domain.PatientDocument;
import java.util.List;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PatientRepository extends MongoRepository<PatientDocument, String> {
  Optional<PatientDocument> findByNationalId(String nationalId);

  List<PatientDocument> findByPersonFullNameContainingIgnoreCase(String name);
}

