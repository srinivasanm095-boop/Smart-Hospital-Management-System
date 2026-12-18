package com.example.hospital.controller;
import com.example.hospital.model.*; import com.example.hospital.repository.*;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import java.util.*; import java.time.*;
@RestController @RequestMapping("/api/appointments") @CrossOrigin(origins="*")
public class AppointmentController {
 private final AppointmentRepository repo; private final PatientRepository patients; private final DoctorRepository doctors; private final MedicalRecordRepository records;
 public AppointmentController(AppointmentRepository r,PatientRepository p,DoctorRepository d,MedicalRecordRepository m){repo=r;patients=p;doctors=d;records=m;}
 @PostMapping public ResponseEntity<?> create(@RequestBody Appointment a){
  if(a.getPatient()==null||!patients.existsById(a.getPatient().getPatientId())) return ResponseEntity.badRequest().body("Register patient first");
  if(a.getDoctor()==null||!doctors.existsById(a.getDoctor().getDoctorId())) return ResponseEntity.badRequest().body("Invalid doctor");
  Doctor d=doctors.findById(a.getDoctor().getDoctorId()).orElseThrow();
  if(!"AVAILABLE".equalsIgnoreCase(d.getAvailabilityStatus())) return ResponseEntity.badRequest().body("Doctor unavailable");
  if(a.getAppointmentDate()==null||a.getAppointmentDate().isBefore(LocalDate.now())) return ResponseEntity.badRequest().body("Appointment date cannot be in the past");
  if(repo.existsByDoctor_DoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(d.getDoctorId(),a.getAppointmentDate(),a.getAppointmentTime(),"CANCELLED")) return ResponseEntity.badRequest().body("Doctor already has an appointment at this time");
  a.setStatus(a.getStatus()==null?"BOOKED":a.getStatus()); return ResponseEntity.ok(repo.save(a));
 }
 @GetMapping public List<Appointment> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Appointment> one(@PathVariable Long id){return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@RequestBody Appointment a){return repo.findById(id).map(old->{if(!List.of("BOOKED","CONFIRMED").contains(old.getStatus())) return ResponseEntity.badRequest().body("Only booked or confirmed appointments can be rescheduled"); old.setAppointmentDate(a.getAppointmentDate());old.setAppointmentTime(a.getAppointmentTime());old.setReason(a.getReason());return ResponseEntity.ok(repo.save(old));}).orElse(ResponseEntity.notFound().build());}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id))return ResponseEntity.notFound().build();repo.deleteById(id);return ResponseEntity.noContent().build();}
 @GetMapping("/patient/{id}") public List<Appointment> patient(@PathVariable Long id){return repo.findByPatient_PatientId(id);}
 @GetMapping("/doctor/{id}") public List<Appointment> doctor(@PathVariable Long id){return repo.findByDoctor_DoctorId(id);}
 @GetMapping("/date/{date}") public List<Appointment> date(@PathVariable @org.springframework.format.annotation.DateTimeFormat(iso=org.springframework.format.annotation.DateTimeFormat.ISO.DATE) LocalDate date){return repo.findByAppointmentDate(date);}
 @PutMapping("/{id}/status/{status}") public ResponseEntity<?> status(@PathVariable Long id,@PathVariable String status){return repo.findById(id).map(a->{if(a.getStatus().equalsIgnoreCase("CANCELLED")&&status.equalsIgnoreCase("COMPLETED"))return ResponseEntity.badRequest().body("Cancelled appointment cannot be completed"); if(status.equalsIgnoreCase("COMPLETED")&&!records.existsByAppointment_AppointmentId(id))return ResponseEntity.badRequest().body("Create consultation record before completing");a.setStatus(status.toUpperCase());return ResponseEntity.ok(repo.save(a));}).orElse(ResponseEntity.notFound().build());}
}
