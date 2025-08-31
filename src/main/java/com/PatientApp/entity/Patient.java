package com.PatientApp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int patientId;
	
	@Column
	private String patientName;
	
	@Column
	private String disease;
	
	@Column
	private String diagnosedByDoctor;
	
	@Column
	private String patientStatus;

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Patient(int patientId, String patientName, String disease, String diagnosedByDoctor, String patientStatus) {
		super();
		this.patientId = patientId;
		this.patientName = patientName;
		this.disease = disease;
		this.diagnosedByDoctor = diagnosedByDoctor;
		this.patientStatus = patientStatus;
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public String getDiagnosedByDoctor() {
		return diagnosedByDoctor;
	}

	public void setDiagnosedByDoctor(String diagnosedByDoctor) {
		this.diagnosedByDoctor = diagnosedByDoctor;
	}

	public String getPatientStatus() {
		return patientStatus;
	}

	public void setPatientStatus(String patientStatus) {
		this.patientStatus = patientStatus;
	}

	@Override
	public String toString() {
		return "Patient [patientId=" + patientId + ", patientName=" + patientName + ", disease=" + disease
				+ ", diagnosedByDoctor=" + diagnosedByDoctor + ", patientStatus=" + patientStatus + "]";
	}
	
	

}
