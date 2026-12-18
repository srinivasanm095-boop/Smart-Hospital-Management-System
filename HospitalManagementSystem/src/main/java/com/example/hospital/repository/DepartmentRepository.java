package com.example.hospital.repository;
import com.example.hospital.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import java.time.*;
public interface DepartmentRepository extends JpaRepository<Department,Long> {  }
