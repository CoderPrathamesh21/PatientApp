package com.PatientApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.PatientApp.entity.Patient;
import com.PatientApp.service.PatientService;

@RestController
public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	@GetMapping("/patients")
	public List<Patient> getPatients() {
		return this.patientService.getAllPatients();
	}
	
	@GetMapping("/patients/{patientId}")
	public Patient getPatientById(@PathVariable int patientId) {
		
		return this.patientService.getPatientById(patientId);
	}
	
	@PostMapping("/patient")
	public Patient addPatient(@RequestBody Patient patient) {
		return this.patientService.addPatient(patient);
		
	}
	
	@PutMapping("/patient")
	public Patient updatePatient(@RequestBody Patient patient) {
		return this.patientService.updatePatient(patient);
		
	}
	
	@DeleteMapping("/patients/{patientId}")
	public ResponseEntity<HttpStatus> deletePatientById(@PathVariable int patientId) {
		try {
			this.patientService.deletePatient(patientId);
			return new ResponseEntity<>(HttpStatus.OK);
		}
		catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
