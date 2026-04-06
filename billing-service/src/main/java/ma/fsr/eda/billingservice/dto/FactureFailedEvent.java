package ma.fsr.eda.billingservice.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FactureFailedEvent {
    private String eventId;
    private String consultationId;
    private String reason;
    private LocalDate dateFailure;
}
