package com.example.hospital.model;
import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="departments")
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long departmentId;
 private String departmentName;
 @Column(columnDefinition="TEXT") private String description;
 private Integer floorNumber;
 private String departmentStatus="ACTIVE";
 @OneToMany(mappedBy="department") @JsonIgnore private List<Doctor> doctors=new ArrayList<>();
}