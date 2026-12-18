package com.example.hospital.controller;
import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import java.time.*;
import java.math.*;
@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins="*")
public class DoctorController {
 private final DoctorRepository repo;
 public DoctorController(DoctorRepository repo) { this.repo=repo; }
 @PostMapping public Doctor create(@RequestBody Doctor x) { return repo.save(x); }
 @GetMapping public List<Doctor> all() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Doctor> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<Doctor> update(@PathVariable Long id,@RequestBody Doctor x) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); x.setDoctorId(id); return ResponseEntity.ok(repo.save(x)); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build(); }

 @GetMapping("/department/{id}") public List<Doctor> byDepartment(@PathVariable Long id){return repo.findByDepartment_DepartmentId(id);}
 @GetMapping("/specialization/{name}") public List<Doctor> bySpecialization(@PathVariable String name){return repo.findBySpecializationIgnoreCase(name);}
 @GetMapping("/available") public List<Doctor> available(){return repo.findByAvailabilityStatusIgnoreCase("AVAILABLE");}

}
