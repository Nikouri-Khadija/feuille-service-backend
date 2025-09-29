package com.example.feuille_service_application.dto;

import com.example.feuille_service_application.entity.OperationOperateur;
import com.example.feuille_service_application.entity.Shift;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AffectationDTO {
    private Long operateurId;
    private Long navireId;
    private Shift shift;
    private OperationOperateur operationOperateur;
}
