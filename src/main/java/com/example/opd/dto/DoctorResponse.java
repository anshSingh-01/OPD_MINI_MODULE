package com.example.opd.dto;

import com.example.opd.entity.Doctor;

public record DoctorResponse(Long id, String name, String specialization) {
    public static DoctorResponse from(Doctor d) { return new DoctorResponse(d.getId(), d.getName(), d.getSpecialization()); }
}
