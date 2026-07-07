package com.accenture.UniversitaRest.service;

import org.springframework.stereotype.Service;

import com.accenture.UniversitaRest.dto.LoginDTO;
import com.accenture.UniversitaRest.exception.NotFoundExeption;
import com.accenture.UniversitaRest.model.User;
import com.accenture.UniversitaRest.security.JwtTool;

@Service
public class AuthService {
    
    private UserService userService;
    private JwtTool jwtTool;

    public AuthService(UserService userService, JwtTool jwtTool) {
        this.userService = userService;
        this.jwtTool = jwtTool;
    }

    /*
        1. verificare che l'utente esiste
        2. se l'utente non esite, lancia una eccezione
        3. se l'utente esiste, generare il token e inviarlo al client
    */

    public String login(LoginDTO loginDTO){
        User user = userService.getByUsername(loginDTO.getUsername());

        if(user != null){
            if(user.getPassword().equals(loginDTO.getPassword())){
                return jwtTool.createToken(user);
            }
            else{
                throw new NotFoundExeption("Utente con questo username/password non trovato");
            }
        }
        else{
            throw new NotFoundExeption("Utente con questo username/password non trovato");
        }
    }
}
