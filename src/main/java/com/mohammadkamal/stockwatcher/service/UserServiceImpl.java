package com.mohammadkamal.stockwatcher.service;

import com.mohammadkamal.stockwatcher.dto.UserRegisterRequestDto;
import com.mohammadkamal.stockwatcher.dto.UserResponseDto;
import com.mohammadkamal.stockwatcher.exception.ResourceAlreadyExistException;
import com.mohammadkamal.stockwatcher.exception.ResourceNotFoundException;
import com.mohammadkamal.stockwatcher.repository.UserRepository;
import com.mohammadkamal.stockwatcher.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }


    @Override
    public void registerUser(UserRegisterRequestDto user) {

        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            throw new ResourceAlreadyExistException("The user with email: " + user.getEmail() + " is already exist");
        }

        User newUser = new User();
        newUser.setFirstName(user.getFirstName());
        newUser.setLastName(user.getLastName());
        newUser.setEmail(user.getEmail());
        newUser.setBirthDate(user.getBirthdate());

        userRepository.save(newUser);
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        if(userRepository.findByEmail(email).isPresent())
        {
            throw new ResourceNotFoundException("User with email: " + email + " not found");
        }

        UserResponseDto user = new UserResponseDto();
        user.setUserId(user.getUserId());
        user.setFirstName(user.getFirstName());
        user.setLastName(user.getLastName());
        user.setEmail(user.getEmail());

        return user;
    }

    @Override
    public List<User> listAllUsers() {
        return userRepository.findAll();
    }
}
