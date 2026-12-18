package com.example.hospital.controller;
import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import java.time.*;
import java.math.*;
@RestController
@RequestMapping("/api/medical-records")
@CrossOrigin(origins="*")
public class MedicalRecordController {
 private final MedicalRecordRepository repo;
 public MedicalRecordController(MedicalRecordRepository repo) { this.repo=repo; }
 @PostMapping public MedicalRecord create(@RequestBody MedicalRecord x) { return repo.save(x); }
 @GetMapping public List<MedicalRecord> all() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<MedicalRecord> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<MedicalRecord> update(@PathVariable Long id,@RequestBody MedicalRecord x) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); x.setRecordId(id); return ResponseEntity.ok(repo.save(x)); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build(); }

 @GetMapping("/patient/{id}") public List<MedicalRecord> patient(@PathVariable Long id){return repo.findByPatient_PatientId(id);}
 @GetMapping("/doctor/{id}") public List<MedicalRecord> doctor(@PathVariable Long id){return repo.findByDoctor_DoctorId(id);}

}
