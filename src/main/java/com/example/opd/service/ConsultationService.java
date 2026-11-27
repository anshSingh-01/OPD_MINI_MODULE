package com.example.opd.service;

import com.example.opd.dto.*;
import com.example.opd.entity.AppointmentStatus;
import com.example.opd.entity.Consultation;
import com.example.opd.exception.BusinessException;
import com.example.opd.repository.AppointmentRepository;
import com.example.opd.repository.ConsultationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultationService {
    private final AppointmentRepository appointments;
    private final ConsultationRepository consultations;
    private final PatientService patients;
    public ConsultationService(AppointmentRepository appointments, ConsultationRepository consultations, PatientService patients) {
        this.appointments = appointments; this.consultations = consultations; this.patients = patients;
    }
    @Transactional
    public ConsultationResponse complete(Long appointmentId, ConsultationRequest request) {
        var appointment = appointments.findById(appointmentId).orElseThrow(() -> new com.example.opd.exception.ResourceNotFoundException("Appointment " + appointmentId + " not found"));
        if (appointment.getStatus() != AppointmentStatus.BOOKED) throw new BusinessException("Consultation can only be added to a booked appointment", HttpStatus.CONFLICT);
        var consultation = consultations.save(new Consultation(appointment, request.bloodPressure().trim(), request.temperature(), request.notes(), LocalDateTime.now()));
        appointment.complete();
        appointments.save(appointment);
        return ConsultationResponse.from(consultation);
    }
    @Transactional(readOnly = true)
    public List<ConsultationResponse> history(Long patientId) {
        patients.getEntity(patientId);
        return consultations.findHistoryForPatient(patientId).stream().map(ConsultationResponse::from).toList();
    }
}
