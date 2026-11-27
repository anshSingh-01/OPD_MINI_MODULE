package com.example.opd.repository;

import com.example.opd.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    boolean existsByDoctorIdAndAppointmentTime(Long doctorId, LocalDateTime appointmentTime);
    @Query("select a from Appointment a join fetch a.patient join fetch a.doctor where a.appointmentTime >= :start and a.appointmentTime < :end order by a.appointmentTime")
    List<Appointment> findForDay(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
