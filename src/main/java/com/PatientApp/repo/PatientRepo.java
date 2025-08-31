package com.PatientApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.PatientApp.entity.Patient;

public interface PatientRepo extends JpaRepository<Patient, Integer>{

}
