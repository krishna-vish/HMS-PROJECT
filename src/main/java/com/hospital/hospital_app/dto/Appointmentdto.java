
package com.hospital.hospital_app.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.hospital.hospital_app.entity.Appointment;
import com.hospital.hospital_app.entity.Patient;

import java.time.LocalDate;

public class Appointmentdto {
	private Long patientId;
	private Long doctorId;
	private Long id;

	private String patientName;
	private String patientEmail;
	private String doctorName;
	private String doctorSpecialization;
	private String patientPhone;

	public String getPatientPhone() {
		return patientPhone;
	}

	public void setPatientPhone(String phone) {
		this.patientPhone = patientPhone;
	}

	public Appointmentdto(Long id, String patientName, String patientEmail, String doctorName,
			String doctorSpecialization, LocalDate appointmentDate) {
		super();
		this.id = id;
		this.patientName = patientName;
		this.patientEmail = patientEmail;
		this.doctorName = doctorName;
		this.doctorSpecialization = doctorSpecialization;
		this.appointmentDate = appointmentDate;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getPatientEmail() {
		return patientEmail;
	}

	public void setPatientEmail(String patientEmail) {
		this.patientEmail = patientEmail;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getDoctorSpecialization() {
		return doctorSpecialization;
	}

	public void setDoctorSpecialization(String doctorSpecialization) {
		this.doctorSpecialization = doctorSpecialization;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@JsonFormat(pattern = "yyyy-MM-dd")
	private LocalDate appointmentDate;

	private String reason;

	public Appointmentdto() {
	}

	public Appointmentdto(Long patientId, Long doctorId, LocalDate appointmentDate, String reason) {
		this.patientId = patientId;
		this.doctorId = doctorId;
		this.appointmentDate = appointmentDate;
		this.reason = reason;
	}

	public Long getPatientId() {
		return patientId;
	}

	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}

	public Long getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Long doctorId) {
		this.doctorId = doctorId;
	}

	public LocalDate getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(LocalDate appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public static Appointmentdto fromEntity(Appointment a) {
		Appointmentdto dto = new Appointmentdto();
		dto.setId(a.getId());
		dto.setAppointmentDate(a.getAppointmentDate() != null ? a.getAppointmentDate() : null);

		Patient p = a.getPatient();
		if (p != null) {
			dto.setPatientId(p.getId());
			dto.setPatientName(p.getName());
			dto.setPatientEmail(p.getEmail());
			dto.setPatientPhone(p.getPhone());
		}
		return dto;
	}

}