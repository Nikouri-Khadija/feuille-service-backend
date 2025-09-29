package com.example.feuille_service_application.dto;

import com.example.feuille_service_application.entity.Shift;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OperateurShiftDTO {
    private String matricule;
    private String nomComplet;
    private Map<Shift, Integer> heuresParShift; // ex: SHIFT1 -> 8, SHIFT2 -> 0
}
