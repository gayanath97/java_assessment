package com.dce.clinic.repository;

import com.dce.clinic.domain.AppointmentDocument;
import java.time.Instant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

public interface AppointmentRepository extends MongoRepository<AppointmentDocument, String> {
  @Query(value = "{ 'practitionerId': ?0, 'status': 'BOOKED', 'startTime': { $lt: ?2 }, 'endTime': { $gt: ?1 } }", exists = true)
  boolean existsBookedOverlap(String practitionerId, Instant newStart, Instant newEnd);

  @Query("""
{
  "practitionerId": ?0,
  "startTime": {
    "$gte": ?1,
    "$lt": ?2
  }
}
""")
  Page<AppointmentDocument> findByPractitionerIdAndStartTimeGreaterThanEqualAndStartTimeLessThan(
      String practitionerId, Instant startInclusive, Instant endExclusive, Pageable pageable);
}

