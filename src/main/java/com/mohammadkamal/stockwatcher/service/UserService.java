package com.mohammadkamal.stockwatcher.service;

import com.mohammadkamal.stockwatcher.dto.UserRegisterRequestDto;
import com.mohammadkamal.stockwatcher.dto.UserResponseDto;
import com.mohammadkamal.stockwatcher.model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface UserService {

    public void registerUser(UserRegisterRequestDto user);
    public UserResponseDto getUserByEmail(String email);
    public List<User> listAllUsers();

}
