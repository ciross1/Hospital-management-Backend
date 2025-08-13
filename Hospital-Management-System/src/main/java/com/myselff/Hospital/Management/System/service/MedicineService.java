package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.docLoginModels.Medicine;
import com.myselff.Hospital.Management.System.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
public class MedicineService implements MedicineServiceInterface {

    private MedicineRepository medicineRepository;


    @Autowired
    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @Override
    public Medicine createMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    @Override
    public List<Medicine> getAllMedicine() {
        return medicineRepository.findAll();
    }

    @Override
    public Boolean deleteMedicine(Long id) {
        Medicine medicineFoundById =   medicineRepository.findById(id).orElse(null);

        if(!ObjectUtils.isEmpty(medicineFoundById)){

            medicineRepository.delete(medicineFoundById);
            return true;
        }else{
            return false;

        }

    }
}
