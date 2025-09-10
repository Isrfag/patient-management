package com.isrfag.patientservice.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatientResponseDTO {
    UUID id;
    String firstName;
    String lastName;
    String email;
    String address;
    LocalDate birthDate;
}
