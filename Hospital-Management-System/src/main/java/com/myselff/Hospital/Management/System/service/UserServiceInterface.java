package com.myselff.Hospital.Management.System.service;

import com.myselff.Hospital.Management.System.userModel.UserDtls;

public interface UserServiceInterface {

    public UserDtls saveUser(UserDtls user);
    public UserDtls saveAdmin(UserDtls user);
}
