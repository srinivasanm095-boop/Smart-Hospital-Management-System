package com.example.hospital.model;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="appointments")
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long appointmentId;
 @ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
 @ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
 private LocalDate appointmentDate; private LocalTime appointmentTime;
 @Column(columnDefinition="TEXT") private String reason;
 private String status="BOOKED"; private LocalDateTime createdAt=LocalDateTime.now();
}