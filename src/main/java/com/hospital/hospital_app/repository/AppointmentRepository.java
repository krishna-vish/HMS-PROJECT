package com.hospital.hospital_app.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.hospital_app.entity.Appointment;
import com.hospital.hospital_app.entity.User;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {


    Page<Appointment> findByDoctor_User_Username(String username, Pageable pageable);


}
