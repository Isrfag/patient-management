package com.isrfag.patientservice.service;

import com.isrfag.patientservice.dto.PatientRequestDTO;
import com.isrfag.patientservice.dto.PatientResponseDTO;

import java.util.List;
import java.util.UUID;

public interface PatientService {
    List<PatientResponseDTO> getAllPatients();
    PatientResponseDTO registerPatient(PatientRequestDTO patientRequest);
    PatientResponseDTO updatePatient(UUID patientId, PatientRequestDTO patientRequest);
}
