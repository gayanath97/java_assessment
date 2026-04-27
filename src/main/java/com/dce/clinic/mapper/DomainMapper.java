package com.dce.clinic.mapper;

import com.dce.clinic.domain.ContactDetails;
import com.dce.clinic.domain.PersonDetails;
import com.dce.clinic.domain.PatientDocument;
import com.dce.clinic.domain.PractitionerDocument;
import com.dce.clinic.dto.ContactDto;
import com.dce.clinic.dto.CreatePatientRequest;
import com.dce.clinic.dto.CreatePractitionerRequest;
import com.dce.clinic.dto.PatientResponse;
import com.dce.clinic.dto.PractitionerResponse;
import com.dce.clinic.dto.PractitionerPersonDetailsDto;
import org.springframework.stereotype.Component;

@Component
public class DomainMapper {
  public PatientDocument toPatientDocument(CreatePatientRequest request) {
    return new PatientDocument(null, request.getNationalId(), toPersonDetails(request.getPerson()));
  }

  public PractitionerDocument toPractitionerDocument(CreatePractitionerRequest request) {
    return new PractitionerDocument(
        null, request.getRegistrationNo(), request.getSpecialty(), toPersonDetails(request.getPerson()));
  }

  public PatientResponse toPatientResponse(PatientDocument doc) {
    var p = doc.getPerson();
    return new PatientResponse(
        doc.getId(),
        doc.getNationalId(),
        p != null ? p.getFullName() : null,
        p != null ? p.getDateOfBirth() : null,
        p != null ? toContactDto(p.getContact()) : null);
  }

  public PractitionerResponse toPractitionerResponse(PractitionerDocument doc) {
    var p = doc.getPerson();
    return new PractitionerResponse(
        doc.getId(),
        doc.getRegistrationNo(),
        doc.getSpecialty(),
        p != null ? p.getFullName() : null,
        p != null ? p.getDateOfBirth() : null,
        p != null ? toContactDto(p.getContact()) : null);
  }

  public PersonDetails toPersonDetails(com.dce.clinic.dto.PersonDetailsDto dto) {
    if (dto == null) {
      return null;
    }
    return new PersonDetails(dto.getFullName(), dto.getDateOfBirth(), toContactDetails(dto.getContact()));
  }

  public PersonDetails toPersonDetails(PractitionerPersonDetailsDto dto) {
    if (dto == null) {
      return null;
    }
    return new PersonDetails(dto.getFullName(), dto.getDateOfBirth(), toContactDetails(dto.getContact()));
  }

  public ContactDetails toContactDetails(ContactDto dto) {
    if (dto == null) {
      return null;
    }
    return new ContactDetails(dto.getEmail(), dto.getPhone());
  }

  public ContactDto toContactDto(ContactDetails details) {
    if (details == null) {
      return null;
    }
    var dto = new ContactDto();
    dto.setEmail(details.getEmail());
    dto.setPhone(details.getPhone());
    return dto;
  }
}

