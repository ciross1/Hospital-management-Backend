package com.myselff.Hospital.Management.System.controller;


import com.myselff.Hospital.Management.System.model.Patient;
import com.myselff.Hospital.Management.System.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class PatientController {

    private PatientService patientService;

    @Autowired
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

/*
@RequestBody is like telling Spring:

"Hey Spring, open this envelope (the HTTP request body) for example in POSTMAN,
read the contents (usually JSON), and convert it into a Patient object for me.

for example in POSTMAN we post it like this:
{
    "name": "Juan",
    "age": 20,
    "blood": "A+",
    "prescription":"xyr",
    "dose": "1st-dose",
    "fees": "24",
    "urgency": "no"
}"
*/

    @PostMapping("/insert")
    public Patient createPatient(@RequestBody Patient patient){

        return patientService.createPatient(patient);
    }

    @GetMapping("/")
    public List<Patient> getAll(){
        return patientService.getAllPatient();
    }

    @DeleteMapping("/delete-patient/{id}")
    public ResponseEntity<Map<String,String>>deletePatient(@PathVariable Long id){
       boolean deletedPatient = patientService.deletePatient(id);

       Map<String, String>response = new HashMap<>();

       if(deletedPatient){
           response.put("Message", "Patient has been deleted");
       }else{
            response.put("Message", "Patient was not possible to be deleted or it has been already deleted");
       }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable  Long id){
        return patientService.getPatientById(id);
    }

    @PutMapping("/update-patient/{id}")
    public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient){
        return patientService.updatePatient(id, patient);
    }
}
