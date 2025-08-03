package com.ms.User.Service.services;

import com.ms.User.Service.entities.User;

import java.util.List;

public interface UserService {

    //create user
    User saveUser(User user);
        //get single user
    public User getUserByUserid(String userId);

    //get all users
    List<User> getAllUsers();

    public User getUserByEmail(String email);



}
