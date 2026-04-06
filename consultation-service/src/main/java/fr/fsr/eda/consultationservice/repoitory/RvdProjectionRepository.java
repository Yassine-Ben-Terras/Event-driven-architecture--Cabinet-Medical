package fr.fsr.eda.consultationservice.repoitory;

import fr.fsr.eda.consultationservice.model.projection.RendezVousProjection;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RvdProjectionRepository extends JpaRepository<RendezVousProjection,Long> {}
