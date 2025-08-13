package com.myselff.Hospital.Management.System.repository;

import com.myselff.Hospital.Management.System.userModel.UserDtls;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserDtls, Long> {

}
