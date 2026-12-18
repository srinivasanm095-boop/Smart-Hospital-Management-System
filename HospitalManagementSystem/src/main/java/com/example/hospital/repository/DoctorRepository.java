package com.example.hospital.repository;
import com.example.hospital.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;
public interface DoctorRepository extends JpaRepository<Doctor,Long> { List<Doctor> findByDepartment_DepartmentId(Long id); List<Doctor> findBySpecializationIgnoreCase(String name); List<Doctor> findByAvailabilityStatusIgnoreCase(String status); }
