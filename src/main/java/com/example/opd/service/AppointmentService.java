package com.example.opd.service;

import com.example.opd.dto.*;
import com.example.opd.entity.Appointment;
import com.example.opd.exception.BusinessException;
import com.example.opd.exception.ResourceNotFoundException;
import com.example.opd.repository.AppointmentRepository;
import com.example.opd.repository.DoctorRepository;
import com.example.opd.repository.PatientRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointments;
    private final PatientRepository patients;
    private final DoctorRepository doctors;
    public AppointmentService(AppointmentRepository appointments, PatientRepository patients, DoctorRepository doctors) {
        this.appointments = appointments; this.patients = patients; this.doctors = doctors;
    }
    @Transactional
    public AppointmentResponse book(AppointmentRequest request) {
        if (request.appointmentTime().isBefore(LocalDateTime.now())) throw new BusinessException("Appointment time cannot be in the past", HttpStatus.BAD_REQUEST);
        var patient = patients.findById(request.patientId()).orElseThrow(() -> new ResourceNotFoundException("Patient " + request.patientId() + " not found"));
        var doctor = doctors.findById(request.doctorId()).orElseThrow(() -> new ResourceNotFoundException("Doctor " + request.doctorId() + " not found"));
        if (appointments.existsByDoctorIdAndAppointmentTime(doctor.getId(), request.appointmentTime())) throw new BusinessException("Doctor already has an appointment at that time", HttpStatus.CONFLICT);
        try {
            return AppointmentResponse.from(appointments.saveAndFlush(new Appointment(patient, doctor, request.appointmentTime())));
        } catch (org.springframework.dao.DataIntegrityViolationException ex) {
            throw new BusinessException("Doctor already has an appointment at that time", HttpStatus.CONFLICT);
        }
    }
    @Transactional(readOnly = true)
    public List<AppointmentResponse> today() {
        LocalDate today = LocalDate.now();
        return appointments.findForDay(today.atStartOfDay(), today.plusDays(1).atStartOfDay()).stream().map(AppointmentResponse::from).toList();
    }
    @Transactional
    public Appointment getForConsultation(Long id) {
        return appointments.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment " + id + " not found"));
    }
}
