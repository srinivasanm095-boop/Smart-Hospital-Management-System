package com.example.hospital.repository;
import com.example.hospital.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Long> { List<MedicalRecord> findByPatient_PatientId(Long id); List<MedicalRecord> findByDoctor_DoctorId(Long id); }
