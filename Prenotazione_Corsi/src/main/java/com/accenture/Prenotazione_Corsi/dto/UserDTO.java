package com.accenture.Prenotazione_Corsi.dto;

import lombok.Data;

@Data
public class UserDTO {
  
    private String nome;

    private String cognome;

    private String username;

    private String password;

    private String email;
}