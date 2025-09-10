package com.isrfag.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatientRequestDTO {
    @NotBlank(message = "First name is required")
    @Size(max = 50, message="First name cannot be greater than 50 characters")
    String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50,message = "Last name cannot be greater than 100 characters")
    String lastName;

    @NotBlank(message = "Email name is required")
    @Email(message = "Email must be valid")
    String email;

    @NotBlank(message = "Address is required")
    String address;

    @NotBlank(message = "Birth date is required")
    String birthDate;

    @NotBlank(message = "Registration date is required")
    String registrationDate;


}
