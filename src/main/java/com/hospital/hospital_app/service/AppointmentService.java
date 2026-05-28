package com.hospital.hospital_app.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hospital.hospital_app.entity.Appointment;
@Service
public interface AppointmentService {

	Appointment bookAppointment(Long patientId, Long doctorId, LocalDate date);

	List<Appointment> getAllAppointments();

	List<Appointment> getAppointmentsByPatient(Long patientId);

	void cancelAppointment(Long appointmentId);
	
	Page<Appointment> listMine(String username, Pageable pageable);

}
