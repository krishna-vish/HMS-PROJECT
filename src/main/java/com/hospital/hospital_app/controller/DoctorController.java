package com.hospital.hospital_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.hospital_app.entity.Doctor;
import com.hospital.hospital_app.entity.Patient;
import com.hospital.hospital_app.repository.DoctorRepository;
import com.hospital.hospital_app.service.DoctorService;
import com.hospital.hospital_app.service.DoctorServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class DoctorController {

	@Autowired
	private DoctorService doctorService;

	public DoctorController() {

	}

	@PostMapping
	public Doctor register(@RequestBody Doctor doctor) {
		return doctorService.saveDoctor(doctor);
	}

	@GetMapping
	public List<Doctor> getAllDoctors() {
		return doctorService.getAllDoctors();
	}

	@GetMapping("/{doctorId}")
	public ResponseEntity<Doctor> getDoctorById(@PathVariable Long doctorId) {
		Doctor doctor = doctorService.getDoctorById(doctorId);
		return ResponseEntity.ok(doctor);
	}

	@DeleteMapping("/{doctorId}")
	public String deleteDoctor(@PathVariable Long doctorId) {
		doctorService.deleteDoctor(doctorId);
		return "Doctor Details deleted successfully";
	}

	@PatchMapping("{doctorId}")
	public ResponseEntity<Doctor> updateDoctor(@PathVariable Long doctorId, @RequestBody Doctor doctor) {
		return ResponseEntity.ok(doctorService.updateDoctor(doctorId, doctor));
	}

}
