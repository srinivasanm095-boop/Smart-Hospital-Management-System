package com.example.hospital.model;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="patients")
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long patientId;
 private String patientName; private String email; private String phone; private LocalDate dateOfBirth; private String gender; private String bloodGroup; private String address;
 private LocalDateTime registeredAt=LocalDateTime.now();
}