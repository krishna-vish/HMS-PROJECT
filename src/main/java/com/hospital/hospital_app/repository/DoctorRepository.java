package com.hospital.hospital_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospital_app.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

	
}
