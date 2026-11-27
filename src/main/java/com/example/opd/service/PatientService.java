package com.example.opd.service;

import com.example.opd.dto.*;
import com.example.opd.entity.Patient;
import com.example.opd.exception.BusinessException;
import com.example.opd.exception.ResourceNotFoundException;
import com.example.opd.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patients;
    public PatientService(PatientRepository patients) { this.patients = patients; }
    @Transactional
    public PatientResponse register(PatientRequest request) {
        if (patients.existsByPhone(request.phone())) throw new BusinessException("Phone already registered", HttpStatus.CONFLICT);
        return PatientResponse.from(patients.save(new Patient(request.name().trim(), request.gender(), request.age(), request.phone())));
    }
    @Transactional(readOnly = true)
    public List<PatientResponse> list(String search) {
        var results = search == null || search.isBlank() ? patients.findAll() : patients.search(search.trim());
        return results.stream().map(PatientResponse::from).toList();
    }
    @Transactional(readOnly = true)
    public Patient getEntity(Long id) { return patients.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient " + id + " not found")); }
}
