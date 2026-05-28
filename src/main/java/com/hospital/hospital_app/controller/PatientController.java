package com.hospital.hospital_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.hospital.hospital_app.dto.PatientDto;
import com.hospital.hospital_app.entity.Patient;
import com.hospital.hospital_app.security.CustomUserDetails;
import com.hospital.hospital_app.service.PatientService;
import com.hospital.hospital_app.service.PatientServiceImpl;

import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

	@Autowired
	private PatientService patientService;

	public PatientController() {

	}
	/*
	 * @PostMapping public Patient register(@RequestBody Patient patient) {
	 * return patientService.registerPatient(patient); }
	 * 
	 * @GetMapping public List<Patient> getAll() { return
	 * patientService.getAllPatients(); }
	 * 
	 * @GetMapping("/{patientId}") public Patient getPatientById(@PathVariable
	 * Long patientId) { return patientService.getPatientById(patientId); }
	 * 
	 * @DeleteMapping("/{patientId}") public String deletePatient(@PathVariable
	 * Long patientId) { patientService.deletePatient(patientId); return
	 * "Patient Details Deleted Successfully"; }
	 */

	@PostMapping
	public PatientDto create(@RequestBody PatientDto dto,@AuthenticationPrincipal CustomUserDetails user) {
		Patient p = dto.toEntity();
		Patient saved = patientService.createPatient(p, user.getUsername());
		return PatientDto.fromEntity(saved);
	}

	@GetMapping("/mine")
	public Page<PatientDto> mine(@AuthenticationPrincipal CustomUserDetails user, Pageable pageable) {
		 System.out.println("[CONTROLLER] /api/patients/mine entered for user=" + (user != null ? user.getUsername() : "null"));
		return patientService.listMine(user.getUsername(), pageable).map(PatientDto::fromEntity);
	}

	@PutMapping("/mine/{id}")
	public PatientDto updateMine(@PathVariable Long id, @RequestBody PatientDto dto, Authentication auth) {
		Patient updated = patientService.updateMine(id, dto.toEntity(), auth.getName());
		return PatientDto.fromEntity(updated);
	}

	@GetMapping()
	public List<Patient> mine1(Authentication auth, @PageableDefault(size = 20) Pageable pageable) {

		return patientService.getAllPatients();
	}

}
