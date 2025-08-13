package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.model.Patient;

import java.util.List;

public interface PatientServiceInterface {

    public Patient createPatient(Patient patient);
    public List<Patient>getAllPatient();
    public Boolean deletePatient(Long id);
    public Patient getPatientById(Long id);
    public Patient updatePatient(Long id, Patient patient);


}
