package com.isrfag.patientservice.mapper;

import com.isrfag.patientservice.dto.PatientRequestDTO;
import com.isrfag.patientservice.dto.PatientResponseDTO;
import com.isrfag.patientservice.model.Patient;
import org.mapstruct.*;

import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface PatientMapper {
    PatientResponseDTO entityToResponseDTO(Patient p);
    Patient requestToEntity(PatientRequestDTO p);

    @Mapping(source = "birthDate", target = "birthDate", qualifiedByName = "parseToLocalDate" )
    @Mapping(target = "registrationDate", ignore = true)
    Patient updateEntity(PatientRequestDTO request,@MappingTarget Patient patient);

    @Named("parseToLocalDate")
    default LocalDate parseToLocalDate(String date) {
        return LocalDate.parse(date);
    }
}
