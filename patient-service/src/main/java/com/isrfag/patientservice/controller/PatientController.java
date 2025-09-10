package com.isrfag.patientservice.controller;

import com.isrfag.patientservice.dto.PatientRequestDTO;
import com.isrfag.patientservice.dto.PatientResponseDTO;
import com.isrfag.patientservice.service.PatientService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {
        return new ResponseEntity<>(patientService.getAllPatients(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> savePatient(@Valid @RequestBody PatientRequestDTO patientRequest) {
        return new ResponseEntity<PatientResponseDTO>(patientService.registerPatient(patientRequest) ,HttpStatus.CREATED);
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID patientId,@RequestBody PatientRequestDTO patientRequest) {
        return new ResponseEntity<>(patientService.updatePatient(patientId, patientRequest), HttpStatus.OK);
    }


}
