package com.isrfag.patientservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    UUID id;

    @NotNull
    String firstName;

    @NotNull
    String lastName;

    @NotNull
    @Email
    @Column(unique = true)
    String email;

    @NotNull
    String address;

    @NotNull
    LocalDate birthDate;

    @NotNull
    LocalDate registrationDate;
}
