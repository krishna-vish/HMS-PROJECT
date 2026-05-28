package com.hospital.hospital_app.dto;

import com.hospital.hospital_app.entity.Patient;

public class PatientDto {

    private Long id;
    private String name;
    private String email;
    private String phone;

    public PatientDto(){
    	
    }
    public PatientDto(Long id, String name, String email, String phone) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Patient toEntity() {
        Patient p = new Patient();
        p.setId(id);
        p.setName(name);
        p.setEmail(email);
        p.setPhone(phone);
        return p;
    }

    public static PatientDto fromEntity(Patient p) {
        return new PatientDto(
            p.getId(),
            p.getName(),
            p.getEmail(),
            p.getPhone()
        );
    }
}
