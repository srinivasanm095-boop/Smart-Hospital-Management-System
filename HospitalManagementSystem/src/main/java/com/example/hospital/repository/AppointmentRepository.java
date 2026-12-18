package com.example.hospital.repository;
import com.example.hospital.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> { List<Appointment> findByPatient_PatientId(Long id); List<Appointment> findByDoctor_DoctorId(Long id); List<Appointment> findByAppointmentDate(LocalDate date); boolean existsByDoctor_DoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(Long doctorId, LocalDate date, LocalTime time, String status); }
