package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.model.Patient;
import com.myselff.Hospital.Management.System.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class PatientService implements PatientServiceInterface{

    private PatientRepository patientRepository;

    @Autowired
    public PatientService ( PatientRepository patientRepository){
        this.patientRepository = patientRepository;
    }


    @Override
    public Patient createPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatient() {
        return patientRepository.findAll();
    }

    @Override
    public Boolean deletePatient(Long id) {
       Patient patient =  patientRepository.findById(id).orElse(null);
       if(!ObjectUtils.isEmpty(patient)){
           patientRepository.delete(patient);
           return true;
       }else{
           return false;
       }
    }

    @Override
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    @Override
    public Patient updatePatient(Long id, Patient patient) {
        Patient patientToBeEdited = patientRepository.findById(id).orElse(null);

        patientToBeEdited.setAge(patient.getAge());
        patientToBeEdited.setBlood(patient.getBlood());
        patientToBeEdited.setDose(patient.getDose());
        patientToBeEdited.setName(patient.getName());
        patientToBeEdited.setFees(patient.getFees());
       patientToBeEdited.setUrgency(patient.getUrgency());
       patientToBeEdited.setPrescription(patient.getUrgency());

       Patient savedPatient = patientRepository.save(patientToBeEdited);


       return savedPatient;
    }


}
