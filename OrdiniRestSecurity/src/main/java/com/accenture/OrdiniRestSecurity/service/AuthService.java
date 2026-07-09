package com.accenture.OrdiniRestSecurity.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.accenture.OrdiniRestSecurity.dto.LoginDTO;
import com.accenture.OrdiniRestSecurity.exception.NotFoundExeption;
import com.accenture.OrdiniRestSecurity.model.User;
import com.accenture.OrdiniRestSecurity.security.JwtTool;


@Service
public class AuthService {
    
    private UserService userService;
    private JwtTool jwtTool;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserService userService,
                       JwtTool jwtTool,
                       PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtTool = jwtTool;
        this.passwordEncoder = passwordEncoder;
    }

    /*
        1. verificare che l'utente esiste
        2. se l'utente non esite, lancia una eccezione
        3. se l'utente esiste, generare il token e inviarlo al client
    */

    public String login(LoginDTO loginDTO) {

        User user = userService.getByUsername(loginDTO.getUsername());

        if (user == null) {
            throw new NotFoundExeption("Utente con questo username/password non trovato");
        }

        if (passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            return jwtTool.createToken(user);
        }

        throw new NotFoundExeption("Utente con questo username/password non trovato");
    }
}
