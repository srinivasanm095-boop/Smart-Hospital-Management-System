package com.example.hospital.repository;
import com.example.hospital.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;
public interface PatientRepository extends JpaRepository<Patient,Long> { Optional<Patient> findByPhone(String phone); List<Patient> findByPatientNameContainingIgnoreCase(String name); }
