package com.PatientApp.service;

import java.util.List;

import com.PatientApp.entity.Patient;

public interface PatientService {
	
	public Patient addPatient(Patient patient);
	
	public Patient getPatientById(int patientId);
	
	public List<Patient> getAllPatients();
	
	public Patient updatePatient(Patient patient);
	
	public void deletePatient(int patientId);

}
