package com.example.opd.repository;

import com.example.opd.entity.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    @Query("select c from Consultation c join fetch c.appointment a join fetch a.doctor where a.patient.id = :patientId order by c.completedAt desc")
    List<Consultation> findHistoryForPatient(@Param("patientId") Long patientId);
}
