package com.myselff.Hospital.Management.System.controller;


import com.myselff.Hospital.Management.System.docLoginModels.Appointment;
import com.myselff.Hospital.Management.System.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v2")
public class AppointmentController {

    private AppointmentService appointmentService;

    @Autowired
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }



    @PostMapping("/insert")
    public Appointment createAppointment (@RequestBody Appointment appointment){

        return appointmentService.createAppointment(appointment);
    }

    @GetMapping("/")
    public List<Appointment> getAll(){
        return appointmentService.getAllAppointment();
    }

    @DeleteMapping("/appointment/{id}")
    public ResponseEntity<Map<String, String>> deleteAppointment(@PathVariable long id){

        boolean deleted = appointmentService.deleteAppointment(id);


        /*You want to send a simple status message, not a complex object or list.
Returning just a String like "Deleted successfully" is plain text, not JSON won't work.
To make it JSON, you can wrap it in a Map or DTO, like { "message": "Deleted successfully" }.*/
// Angular's HttpClient expects JSON by default and tries to parse the response as JSON.
        //That's why in this case we are using Map
        Map<String, String> response = new HashMap<>();

        if(deleted){
             response.put("message","Appointment deleted successfully.");
            return ResponseEntity.ok(response);
        }else{
             response.put("message","Appointment already deleted or id doesn't exist");
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
    }


}
