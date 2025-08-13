package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.docLoginModels.Medicine;

import java.util.List;

public interface MedicineServiceInterface {

    public Medicine createMedicine(Medicine medicine);
    public List<Medicine> getAllMedicine();
    public Boolean deleteMedicine(Long id);

}
