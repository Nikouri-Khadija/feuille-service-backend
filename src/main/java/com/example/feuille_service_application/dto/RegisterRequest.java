package com.example.feuille_service_application.dto;



import com.example.feuille_service_application.entity.Role;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RegisterRequest {
    private String username;
    private String password;
    private Role role;
}
