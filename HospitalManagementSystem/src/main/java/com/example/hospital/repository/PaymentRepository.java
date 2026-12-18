package com.example.hospital.repository;
import com.example.hospital.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;
public interface PaymentRepository extends JpaRepository<Payment,Long> { List<Payment> findByPatient_PatientId(Long id); List<Payment> findByPaymentStatusIgnoreCase(String status); List<Payment> findByAppointment_AppointmentId(Long id); }
