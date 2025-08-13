package com.myselff.Hospital.Management.System.repository;

import com.myselff.Hospital.Management.System.docLoginModels.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {
}
