package com.hospital.hospital_app.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.Max;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})

@Entity
@Table
public class Doctor {

	@Id
	@Column
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column()
	private String name;

	@Column()
	private String specialization;
	
	@Column()
	private Integer ConsultingFee;
	
	@Column()
	@Email
	private String Email;
	
	@Column()	
	private String Phone;
	

	 @OneToOne(optional = false, fetch = FetchType.LAZY)
	  @JoinColumn(name = "user_id", nullable = false, unique = true)
	  private User user; 


	public Doctor() {

	}

	
	public Doctor(Long id, String name, String specialization
			, Integer consultingFee, String email, String phone) {
		super();
		this.id = id;
		this.name = name;
		this.specialization = specialization;
		this.ConsultingFee = consultingFee;
		this.Email = email;
		this.Phone = phone;
	}


	public String getEmail() {
		return Email;
	}


	public void setEmail(String email) {
		Email = email;
	}


	public String getPhone() {
		return Phone;
	}


	public void setPhone(String phone) {
		Phone = phone;
	}


	public Integer getConsultingFee() {
		return ConsultingFee;
	}

	public void setConsultingFee(Integer consultingFee) {
		ConsultingFee = consultingFee;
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

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

}
