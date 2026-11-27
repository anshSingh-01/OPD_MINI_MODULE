package com.example.opd.dto;

import com.example.opd.entity.Consultation;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ConsultationResponse(Long id, Long appointmentId, LocalDateTime appointmentTime,
                                  String doctorName, String bloodPressure, BigDecimal temperature,
                                  String notes, LocalDateTime completedAt) {
    public static ConsultationResponse from(Consultation c) {
        var a = c.getAppointment();
        return new ConsultationResponse(c.getId(), a.getId(), a.getAppointmentTime(), a.getDoctor().getName(),
                c.getBloodPressure(), c.getTemperature(), c.getNotes(), c.getCompletedAt());
    }
}
