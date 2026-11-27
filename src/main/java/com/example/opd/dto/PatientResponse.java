package com.example.opd.dto;

import com.example.opd.entity.Gender;
import com.example.opd.entity.Patient;

public record PatientResponse(Long id, String name, Gender gender, Integer age, String phone) {
    public static PatientResponse from(Patient p) { return new PatientResponse(p.getId(), p.getName(), p.getGender(), p.getAge(), p.getPhone()); }
}
