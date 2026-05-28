package com.hospital.hospital_app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.hospital_app.entity.Doctor;
@Service
public interface DoctorService {

	Doctor saveDoctor(Doctor doctor);
	
	List<Doctor> getAllDoctors();
	
	Doctor getDoctorById(Long id);
	
	String deleteDoctor(Long id);
	
	Doctor updateDoctor(Long id, Doctor doctorDetails);
}
