package com.example.opd.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "patient", uniqueConstraints = @UniqueConstraint(name = "uk_patient_phone", columnNames = "phone"))
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String name;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 10)
    private Gender gender;
    @Column(nullable = false)
    private Integer age;
    @Column(nullable = false, length = 10)
    private String phone;

    protected Patient() { }
    public Patient(String name, Gender gender, Integer age, String phone) {
        this.name = name; this.gender = gender; this.age = age; this.phone = phone;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public Gender getGender() { return gender; }
    public Integer getAge() { return age; }
    public String getPhone() { return phone; }
}
