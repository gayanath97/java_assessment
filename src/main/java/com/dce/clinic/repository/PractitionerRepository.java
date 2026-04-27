package com.dce.clinic.repository;

import com.dce.clinic.domain.PractitionerDocument;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PractitionerRepository extends MongoRepository<PractitionerDocument, String> {
  Optional<PractitionerDocument> findByRegistrationNo(String registrationNo);
}

