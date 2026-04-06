package fr.fsr.eda.consultationservice.event.producer;

import fr.fsr.eda.consultationservice.event.dto.ConsultationCreatedEvent;
import fr.fsr.eda.consultationservice.model.Consultation;
import fr.fsr.eda.consultationservice.model.projection.RendezVousProjection;
import fr.fsr.eda.consultationservice.repoitory.RvdProjectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ConsultationEventProducer {
    private final RvdProjectionRepository rvdProjectionRepository;
    private final KafkaTemplate<String, ConsultationCreatedEvent> kafkaTemplate;
    public void publishConsultationCreated(Consultation consultation) {

        RendezVousProjection rendezVousProjection =
                rvdProjectionRepository.findById(consultation.getRendezVousId())
                        .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));

        ConsultationCreatedEvent event = new ConsultationCreatedEvent(
                UUID.randomUUID().toString(),
                consultation.getId().toString(),
                consultation.getRendezVousId().toString(),
                rendezVousProjection.getPatientId().toString(),
                rendezVousProjection.getMedecinId().toString(),
                consultation.getDateConsultation(),
                rendezVousProjection.getStatut()
        );

        kafkaTemplate.send("consultation.created",
                consultation.getId().toString(),
                event);
    }
}
