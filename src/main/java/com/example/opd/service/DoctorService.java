package com.example.opd.service;

import com.example.opd.dto.DoctorResponse;
import com.example.opd.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctors;
    public DoctorService(DoctorRepository doctors) { this.doctors = doctors; }
    @Transactional(readOnly = true)
    public List<DoctorResponse> list() { return doctors.findAllByOrderByNameAsc().stream().map(DoctorResponse::from).toList(); }
}
