package ma.fsr.eda.billingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultationCreatedEvent {
    private String eventId;
    private String consultationId;
    private String rendezVousId;
    private String patientId;
    private String medecinId;
    private LocalDate dateConsultation;
    private String statut;
}
