package com.example.feuille_service_application.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MarchandiseDTO {
    private Long id;
    private String nom;
    private List<String> equipementsCodes;
}
