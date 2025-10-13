package com.mohammadkamal.stockwatcher.service;

import com.mohammadkamal.stockwatcher.model.User;

import java.util.List;

public interface UserService {

    public void registerUser(User user);
    public User getUserByEmail(String email);
    public List<User> listAllUsers();

}
