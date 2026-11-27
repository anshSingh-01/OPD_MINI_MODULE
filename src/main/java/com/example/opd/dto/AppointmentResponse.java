package com.example.opd.dto;

import com.example.opd.entity.Appointment;
import com.example.opd.entity.AppointmentStatus;
import java.time.LocalDateTime;

public record AppointmentResponse(Long id, Long patientId, String patientName, Long doctorId,
                                  String doctorName, LocalDateTime appointmentTime, AppointmentStatus status) {
    public static AppointmentResponse from(Appointment a) {
        return new AppointmentResponse(a.getId(), a.getPatient().getId(), a.getPatient().getName(),
                a.getDoctor().getId(), a.getDoctor().getName(), a.getAppointmentTime(), a.getStatus());
    }
}
