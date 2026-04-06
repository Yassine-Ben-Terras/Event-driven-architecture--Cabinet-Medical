package fr.fsr.eda.consultationservice.event.dto;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Data
public class RendezVousCreatedEvent {
    @Id
    private Long eventId;
    private Long rendezVousId;
    private Long patientId;
    private Long medecinId;
    private LocalDateTime dateRendezVous;
    private String status;
}
