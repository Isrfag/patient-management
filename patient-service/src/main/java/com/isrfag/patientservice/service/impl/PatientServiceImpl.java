package com.isrfag.patientservice.service.impl;

import com.isrfag.patientservice.dto.PatientRequestDTO;
import com.isrfag.patientservice.dto.PatientResponseDTO;
import com.isrfag.patientservice.exception.EmailAlreadyException;
import com.isrfag.patientservice.exception.PatientNotFoundException;
import com.isrfag.patientservice.mapper.PatientMapper;
import com.isrfag.patientservice.model.Patient;
import com.isrfag.patientservice.repository.PatientRepository;
import com.isrfag.patientservice.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;;

    public PatientServiceImpl(PatientRepository patientRepository, PatientMapper patientMapper) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
    }

    public List<PatientResponseDTO> getAllPatients() {
        log.info("Starting getAllPatients");
         return patientRepository.findAll().stream().map(
                 patientMapper::entityToResponseDTO
         ).collect(Collectors.toList());
    }

    public PatientResponseDTO registerPatient(PatientRequestDTO patientRequest) {
        log.info("Starting registerPatient");

        if (patientRepository.existsByEmail(patientRequest.getEmail()))
            throw new EmailAlreadyException("A patient with this email already exists" + patientRequest.getEmail());
        return patientMapper.entityToResponseDTO(
                patientRepository.save(patientMapper.requestToEntity(patientRequest)));
    }

    public PatientResponseDTO updatePatient(UUID patientId, PatientRequestDTO patientRequest) {
        log.info("Starting updatePatient");
        Patient patient = patientRepository.findById(patientId).orElseThrow(
                () ->  new PatientNotFoundException("Patient not found" + patientId));

        if (patientRepository.existsByEmailAndIdNot (patientRequest.getEmail(),patientId))
            throw new EmailAlreadyException("A patient with this email already exists" + patientRequest.getEmail());
        Patient updatedPatient = patientRepository.save(patientMapper.updateEntity(patientRequest,patient));
        return patientMapper.entityToResponseDTO(updatedPatient);
    }

}
