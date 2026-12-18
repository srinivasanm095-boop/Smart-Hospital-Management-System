package com.example.hospital.controller;
import com.example.hospital.model.*;
import com.example.hospital.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;
import java.time.*;
import java.math.*;
@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins="*")
public class PaymentController {
 private final PaymentRepository repo;
 public PaymentController(PaymentRepository repo) { this.repo=repo; }
 @PostMapping public Payment create(@RequestBody Payment x) { return repo.save(x); }
 @GetMapping public List<Payment> all() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Payment> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
 @PutMapping("/{id}") public ResponseEntity<Payment> update(@PathVariable Long id,@RequestBody Payment x) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); x.setPaymentId(id); return ResponseEntity.ok(repo.save(x)); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build(); }

 @GetMapping("/patient/{id}") public List<Payment> patient(@PathVariable Long id){return repo.findByPatient_PatientId(id);}
 @GetMapping("/status/{status}") public List<Payment> status(@PathVariable String status){return repo.findByPaymentStatusIgnoreCase(status);}
 @GetMapping("/appointment/{id}") public List<Payment> appointment(@PathVariable Long id){return repo.findByAppointment_AppointmentId(id);}

}
