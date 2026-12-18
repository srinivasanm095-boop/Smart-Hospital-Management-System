package com.example.hospital.model;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="doctors")
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long doctorId;
 private String doctorName; private String email; private String phone; private String specialization; private String qualification;
 private BigDecimal consultationFee; private String availabilityStatus="AVAILABLE";
 @ManyToOne @JoinColumn(name="department_id") private Department department;
}