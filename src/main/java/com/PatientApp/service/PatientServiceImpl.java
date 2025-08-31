package com.PatientApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.PatientApp.entity.Patient;
import com.PatientApp.repo.PatientRepo;

@Service
public class PatientServiceImpl implements PatientService {
	
	@Autowired
	private PatientRepo patientRepo;

	@Override
	public Patient addPatient(Patient patient) {
		patientRepo.save(patient);
		return patient;
	}

	@Override
	public Patient getPatientById(int patientId) {
		Patient patient = patientRepo.findById(patientId).get();
		return patient;
	}

	@Override
	public List<Patient> getAllPatients() {
		return patientRepo.findAll();
		
	}

	@Override
	public Patient updatePatient(Patient patient) {
		patientRepo.save(patient);
		return patient;
	}

	@Override
	public void deletePatient(int patientId) {
		
		patientRepo.deleteById(patientId);
		
	}

}
