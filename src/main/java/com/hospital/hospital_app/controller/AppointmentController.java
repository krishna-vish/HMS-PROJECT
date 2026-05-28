package com.hospital.hospital_app.controller;

import com.hospital.hospital_app.dto.Appointmentdto;
import com.hospital.hospital_app.entity.Appointment;
import com.hospital.hospital_app.entity.Patient;
import com.hospital.hospital_app.security.CustomUserDetails;
import com.hospital.hospital_app.service.AppointmentService;
import com.hospital.hospital_app.service.AppointmentServiceImpl;
import com.hospital.hospital_app.service.DoctorService;
import com.hospital.hospital_app.service.DoctorServiceImpl;
import com.hospital.hospital_app.service.PatientService;
import com.hospital.hospital_app.service.PatientServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:5173")
public class AppointmentController {

	@Autowired
	private  AppointmentService appointmentService;
	@Autowired
	private  PatientService patientService;
	@Autowired
	private  DoctorService doctorService;

	public AppointmentController(AppointmentServiceImpl appointmentService, PatientServiceImpl patientService,
			DoctorServiceImpl doctorService) {
		this.appointmentService = appointmentService;
		this.patientService = patientService;
		this.doctorService = doctorService;
	}

	@PostMapping
	public ResponseEntity<Appointment> bookAppointment(@RequestBody Appointmentdto req) {

		Appointment saved = appointmentService.bookAppointment(req.getPatientId(), req.getDoctorId(),
				req.getAppointmentDate()

		);
		// System.out.println(ResponseEntity.status(HttpStatus.CREATED).body(saved));
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@GetMapping
	public List<Appointment> getAllAppointments() {
		return appointmentService.getAllAppointments();
	}

	@GetMapping("/patients/{patientId}")
	public ResponseEntity<Patient> getPatientById(@PathVariable Long patientId) {
		Patient patient = patientService.getPatientById(patientId);

		return ResponseEntity.ok(patient);
	}

	@DeleteMapping("/{AppointmentId}")
	public void cancelAppointmentById(@PathVariable Long AppointmentId) {

		Authentication a = SecurityContextHolder.getContext().getAuthentication();
		System.out.println("[Service] Principal=" + (a != null ? a.getName() : "null") + " Authorities="
				+ (a != null ? a.getAuthorities() : "null"));

		appointmentService.cancelAppointment(AppointmentId);
	}
	
	@GetMapping("/mine")
	@PreAuthorize("hasRole('DOCTOR')")
	public Page<Appointmentdto> myAppointments(@AuthenticationPrincipal CustomUserDetails user,
	                                           Pageable pageable) {
	    return appointmentService.listMine(user.getUsername(), pageable)
	                             .map(Appointmentdto::fromEntity);
	}
}