package com.accenture.UniversitaRest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.UniversitaRest.dto.LoginDTO;
import com.accenture.UniversitaRest.dto.UserDTO;
import com.accenture.UniversitaRest.model.User;
import com.accenture.UniversitaRest.service.AuthService;
import com.accenture.UniversitaRest.service.UserService;

@RestController
public class AuthController {
    
    private UserService userService;
    private AuthService authService;

    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/auth/registrazione")
    public User register(@RequestBody UserDTO userDTO){
        return userService.save(userDTO);
    }

    @GetMapping("/auth/login")
    public String login(@RequestBody LoginDTO loginDTO){
        return authService.login(loginDTO);
    }
}
