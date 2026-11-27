package com.example.opd.repository;

import com.example.opd.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByPhone(String phone);
    @Query("select p from Patient p where lower(p.name) like lower(concat('%', :search, '%')) or p.phone like concat('%', :search, '%') order by p.name")
    List<Patient> search(@Param("search") String search);
}
