package fr.fsr.eda.consultationservice.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultationDto {
    LocalDate dateConsultation ;
    String rapport ;
    Long rendezVousId ;
}