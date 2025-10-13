package com.mohammadkamal.stockwatcher.service;

import com.mohammadkamal.stockwatcher.model.User;

import java.util.List;

public interface UserService {

    public void registerUser(UserRegisterRequestDto user);
    public UserResponseDto getUserByEmail(String email);
    public List<User> listAllUsers();

}
