package com.example.opd.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultation")
public class Consultation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "appointment_id", nullable = false, unique = true)
    private Appointment appointment;
    @Column(name = "blood_pressure", nullable = false, length = 20)
    private String bloodPressure;
    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal temperature;
    @Column(length = 1000)
    private String notes;
    @Column(name = "completed_at", nullable = false)
    private LocalDateTime completedAt;

    protected Consultation() { }
    public Consultation(Appointment appointment, String bloodPressure, BigDecimal temperature, String notes, LocalDateTime completedAt) {
        this.appointment = appointment; this.bloodPressure = bloodPressure; this.temperature = temperature;
        this.notes = notes; this.completedAt = completedAt;
    }
    public Long getId() { return id; }
    public Appointment getAppointment() { return appointment; }
    public String getBloodPressure() { return bloodPressure; }
    public BigDecimal getTemperature() { return temperature; }
    public String getNotes() { return notes; }
    public LocalDateTime getCompletedAt() { return completedAt; }
}
