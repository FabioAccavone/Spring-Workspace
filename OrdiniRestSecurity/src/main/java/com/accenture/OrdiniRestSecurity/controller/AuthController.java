package com.accenture.OrdiniRestSecurity.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.accenture.OrdiniRestSecurity.dto.LoginDTO;
import com.accenture.OrdiniRestSecurity.dto.UserDTO;
import com.accenture.OrdiniRestSecurity.model.User;
import com.accenture.OrdiniRestSecurity.service.AuthService;
import com.accenture.OrdiniRestSecurity.service.UserService;

import jakarta.validation.Valid;



@RestController
@CrossOrigin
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

    @PostMapping("/auth/login")
    public String login(@RequestBody @Valid LoginDTO loginDTO){
        return authService.login(loginDTO);
    }
}
