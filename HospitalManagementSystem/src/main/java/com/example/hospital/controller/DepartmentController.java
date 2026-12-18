package com.example.hospital.controller;
import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import java.time.*;
import java.math.*;
@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins="*")
public class DepartmentController {
 private final DepartmentRepository repo;
 public DepartmentController(DepartmentRepository repo) { this.repo=repo; }
 @PostMapping public Department create(@RequestBody Department x) { return repo.save(x); }
 @GetMapping public List<Department> all() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Department> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<Department> update(@PathVariable Long id,@RequestBody Department x) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); x.setDepartmentId(id); return ResponseEntity.ok(repo.save(x)); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build(); }

}
