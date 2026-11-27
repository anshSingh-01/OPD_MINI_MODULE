package com.example.opd.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "doctor", uniqueConstraints = @UniqueConstraint(name = "uk_doctor_name", columnNames = "name"))
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    @Column(nullable = false, length = 100)
    private String specialization;

    protected Doctor() { }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
}
