package com.example.hospital.model;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="medical_records")
public class MedicalRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long recordId;
 @ManyToOne(optional=false) @JoinColumn(name="patient_id") private Patient patient;
 @ManyToOne(optional=false) @JoinColumn(name="doctor_id") private Doctor doctor;
 @OneToOne(optional=false) @JoinColumn(name="appointment_id",unique=true) private Appointment appointment;
 @Column(columnDefinition="TEXT") private String symptoms;
 @Column(columnDefinition="TEXT") private String diagnosis;
 @Column(columnDefinition="TEXT") private String prescription;
 @Column(columnDefinition="TEXT") private String notes;
 private LocalDateTime recordDate=LocalDateTime.now();
}