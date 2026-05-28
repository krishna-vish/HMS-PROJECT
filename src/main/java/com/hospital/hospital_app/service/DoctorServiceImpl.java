package com.hospital.hospital_app.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hospital.hospital_app.entity.Doctor;
import com.hospital.hospital_app.exception.ResourceNotFoundException;
import com.hospital.hospital_app.repository.DoctorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	private DoctorRepository doctorRepository;

	public Doctor saveDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}

	public List<Doctor> getAllDoctors() {
		return doctorRepository.findAll();
	}

	public Doctor getDoctorById(Long id) {
		return doctorRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
	}

	public String deleteDoctor(Long id) {
		if (!doctorRepository.existsById(id)) {
			throw new ResourceNotFoundException("Doctor not found with id: " + id);
		}
		doctorRepository.deleteById(id);
		return "Doctor Deleted Successfully";
	}

	@Transactional
	public Doctor updateDoctor(Long id, Doctor doctorDetails) {
	    Doctor doctor = doctorRepository.findById(id)
	        .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));

	    if (doctorDetails.getConsultingFee() != null) {
	        doctor.setConsultingFee(doctorDetails.getConsultingFee());
	    }
	    if (doctorDetails.getEmail() != null) {
	        doctor.setEmail(doctorDetails.getEmail());
	    }
	    if (doctorDetails.getPhone() != null) {
	        doctor.setPhone(doctorDetails.getPhone());
	    }
	    if (doctorDetails.getName() != null) {
	        doctor.setName(doctorDetails.getName());
	    }
	    if (doctorDetails.getSpecialization() != null) {
	        doctor.setSpecialization(doctorDetails.getSpecialization());
	    }

	    return doctorRepository.save(doctor);
	}
}
