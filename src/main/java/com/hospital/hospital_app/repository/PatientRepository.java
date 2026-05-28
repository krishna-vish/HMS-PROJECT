package com.hospital.hospital_app.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospital_app.entity.Patient;
import com.hospital.hospital_app.entity.User;

public interface PatientRepository extends JpaRepository<Patient, Long> {

	Page<Patient> findByCreatedBy(User user, Pageable pageable);

	Optional<Patient> findByIdAndCreatedBy(Long id, User user);

}
