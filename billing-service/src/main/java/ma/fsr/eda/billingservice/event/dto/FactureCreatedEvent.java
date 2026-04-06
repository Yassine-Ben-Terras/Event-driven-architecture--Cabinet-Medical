package ma.fsr.eda.billingservice.event.dto;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FactureCreatedEvent {
    @Id
    private String eventId;
    private String factureId;
    private String consultationId;
    private String patientId;
    private Double montant;
    private String statut;
    private LocalDate dateCreation;
}
