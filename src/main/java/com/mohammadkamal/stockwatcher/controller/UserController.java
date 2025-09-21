package com.mohammadkamal.stockwatcher.controller;

import com.mohammadkamal.stockwatcher.dto.UserRegisterRequestDto;
import com.mohammadkamal.stockwatcher.dto.UserResponseDto;
import com.mohammadkamal.stockwatcher.model.User;
import com.mohammadkamal.stockwatcher.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public void registerUser(@RequestBody UserRegisterRequestDto user){
        userService.registerUser(user);
    }

    @GetMapping("/email")
    public UserResponseDto getUserByEmail(@PathVariable String email){
        return userService.getUserByEmail(email);
    }

    @GetMapping
    List<User> listAllUsers(){
        return userService.listAllUsers();
    }
}
