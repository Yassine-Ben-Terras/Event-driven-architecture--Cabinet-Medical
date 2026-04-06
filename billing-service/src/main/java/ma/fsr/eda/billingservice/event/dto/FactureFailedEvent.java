package ma.fsr.eda.billingservice.event.dto;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FactureFailedEvent {
    @Id
    private String eventId;
    private String consultationId;
    private String reason;
    private LocalDate dateFailure;
}