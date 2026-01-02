package com.o1a.patient_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.o1a.patient_service.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Object>{
    boolean existsByEmail(String Email);
}
