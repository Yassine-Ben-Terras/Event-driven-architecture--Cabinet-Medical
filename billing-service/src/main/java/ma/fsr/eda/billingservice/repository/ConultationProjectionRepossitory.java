package ma.fsr.eda.billingservice.repository;

import ma.fsr.eda.billingservice.model.Projection.ConsultationProjection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConultationProjectionRepossitory extends JpaRepository<ConsultationProjection,Long> {
}
