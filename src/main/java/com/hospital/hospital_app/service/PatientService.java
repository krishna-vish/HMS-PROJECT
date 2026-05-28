package com.hospital.hospital_app.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hospital.hospital_app.entity.Patient;

@Service
public interface PatientService {

//	Patient registerPatient(Patient patient);

List<Patient> getAllPatients();

	Patient getPatientById(Long id);
	
//	 void deletePatient(Long id);
	Patient createPatient(Patient p, String username);
	Patient updateMine(Long id, Patient p, String username);
	Page<Patient> listMine(String username, Pageable pageable);
}
