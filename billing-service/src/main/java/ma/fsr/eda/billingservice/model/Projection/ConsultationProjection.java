package ma.fsr.eda.billingservice.model.Projection;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity

public class ConsultationProjection {
    @Id
    private String consultationId;
    private String  rendezVousId ;
    private LocalDate dateConsultation ;
    private String rapport ;

}
