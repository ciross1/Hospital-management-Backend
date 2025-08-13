package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.repository.UserRepository;
import com.myselff.Hospital.Management.System.userModel.UserDtls;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserService implements UserServiceInterface {

    UserRepository userRepository;


    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserDtls saveUser(UserDtls user) {

        user.setRole("ROLE_USER");
        user.setEnabled(true);
        user.setAccountNonLocked(true);
        user.setFailedAttempt(0);

        String encodePassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodePassword);

        UserDtls saveUser = userRepository.save(user);

        return saveUser;


    }

    @Override
    public UserDtls saveAdmin(UserDtls user) {

        user.setRole("ROLE_ADMIN");
        user.setEnabled(true);
        user.setAccountNonLocked(true);
        user.setFailedAttempt(0);

        String encodePassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodePassword);  System.out.println(encodePassword);
        UserDtls saveUser = userRepository.save(user);
        return saveUser;
    }
}
