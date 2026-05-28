package com.hospital.hospital_app.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hospital.hospital_app.entity.Doctor;
import com.hospital.hospital_app.entity.Patient;
import com.hospital.hospital_app.entity.User;
import com.hospital.hospital_app.exception.ResourceNotFoundException;
import com.hospital.hospital_app.repository.PatientRepository;
import com.hospital.hospital_app.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

	@Autowired
    private  PatientRepository patientRepository;
	@Autowired
    private  UserRepository userRepository;

    public Patient createPatient(Patient p, String username) {
    	System.out.println("DB lookup: " + username);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        p.setCreatedBy(user);
        return patientRepository.save(p);
    }
    public List<Patient> getAllPatients() {
		return patientRepository.findAll();
	}


    public Page<Patient> listMine(String username, Pageable pageable) {
    	System.out.println("JWT username = " + username);
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("Invalid JWT username: " + username));
        return patientRepository.findByCreatedBy(user, pageable);
    }

    public Patient updateMine(Long id, Patient p, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient existing = patientRepository.findByIdAndCreatedBy(id, user)
                .orElseThrow(() -> new RuntimeException("Unauthorized or missing patient"));

        existing.setName(p.getName());
        existing.setEmail(p.getEmail());
        existing.setPhone(p.getPhone());

        return patientRepository.save(existing);
    }

	@Override
	public Patient getPatientById(Long id) {
			return patientRepository.findById(id)
					.orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
		}
	}
