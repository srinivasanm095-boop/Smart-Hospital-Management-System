package com.example.hospital.controller;
import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import java.time.*;
import java.math.*;
@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins="*")
public class PatientController {
 private final PatientRepository repo;
 public PatientController(PatientRepository repo) { this.repo=repo; }
 @PostMapping public Patient create(@RequestBody Patient x) { return repo.save(x); }
 @GetMapping public List<Patient> all() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Patient> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<Patient> update(@PathVariable Long id,@RequestBody Patient x) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); x.setPatientId(id); return ResponseEntity.ok(repo.save(x)); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build(); }

 @GetMapping("/search") public List<Patient> search(@RequestParam String name){return repo.findByPatientNameContainingIgnoreCase(name);}
 @GetMapping("/phone/{phone}") public ResponseEntity<Patient> phone(@PathVariable String phone){return repo.findByPhone(phone).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}

}
