package com.hospital.hospital_app.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hospital.hospital_app.entity.Appointment;
import com.hospital.hospital_app.entity.Doctor;
import com.hospital.hospital_app.entity.Patient;
import com.hospital.hospital_app.entity.User;
import com.hospital.hospital_app.exception.ResourceNotFoundException;
import com.hospital.hospital_app.repository.AppointmentRepository;
import com.hospital.hospital_app.repository.DoctorRepository;
import com.hospital.hospital_app.repository.PatientRepository;
import com.hospital.hospital_app.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService{

	@Autowired
	private AppointmentRepository appointmentRepository;
	@Autowired
	private PatientRepository patientRepository;
	@Autowired
	private DoctorRepository doctorRepository;
	@Autowired
	private UserRepository userRepository;

	public Appointment bookAppointment(Long patientId, Long doctorId, LocalDate date) {

		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));

		Doctor doctor = doctorRepository.findById(doctorId)
				.orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));

		Appointment appointment = new Appointment();
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
		appointment.setAppointmentDate(date);

		return appointmentRepository.save(appointment);
	}

	public List<Appointment> getAllAppointments() {
		return appointmentRepository.findAll();
	}

	public List<Appointment> getAppointmentsByPatient(Long patientId) {

		return appointmentRepository.findAll().stream().filter(a -> a.getPatient().getId().equals(patientId))
				.collect(Collectors.toList());
	}
	

	public void cancelAppointment(Long appointmentId) {
		if (!appointmentRepository.existsById(appointmentId)) {
			throw new ResourceNotFoundException("Appointment not found with id: " + appointmentId);
		}
		appointmentRepository.deleteById(appointmentId);
	}
	
	@Override
	public Page<Appointment> listMine(String username, Pageable pageable) {
	    return appointmentRepository.findByDoctor_User_Username(username, pageable);
	}
}
