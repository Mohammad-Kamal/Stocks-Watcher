package com.mohammadkamal.stockwatcher.service;

import com.mohammadkamal.stockwatcher.exception.ResourceAlreadyExistException;
import com.mohammadkamal.stockwatcher.exception.ResourceNotFoundException;
import com.mohammadkamal.stockwatcher.repository.UserRepository;
import com.mohammadkamal.stockwatcher.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }


    @Override
    public void registerUser(UserRegisterRequestDto user) {

    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        return null;
    }

    @Override
    public List<User> listAllUsers() {
        return List.of();
    }
}
