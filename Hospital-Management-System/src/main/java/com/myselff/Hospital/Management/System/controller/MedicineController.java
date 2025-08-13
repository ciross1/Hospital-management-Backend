package com.myselff.Hospital.Management.System.controller;


import com.myselff.Hospital.Management.System.docLoginModels.Medicine;
import com.myselff.Hospital.Management.System.service.MedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v3")
public class MedicineController {

    private MedicineService medicineService;

    @Autowired
    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }





    @PostMapping("/insert")
    public Medicine createMedicine(@RequestBody Medicine medicine){
        return medicineService.createMedicine(medicine);
    }

    @GetMapping("/")
    public List<Medicine> getAll(){
        return medicineService.getAllMedicine();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>>deleteMedicine(@PathVariable Long id){


        boolean deletedMedicine = medicineService.deleteMedicine(id);

        Map<String, String> message = new HashMap<>();
        if (deletedMedicine){

            message.put("message", "medicine has been deleted");
        }else{
            message.put("message", "medicine has been not been deleted or it has been already deleted");
        }

        return ResponseEntity.ok(message);

    }




}
