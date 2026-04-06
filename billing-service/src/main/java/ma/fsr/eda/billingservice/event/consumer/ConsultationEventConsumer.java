package ma.fsr.eda.billingservice.event.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.fsr.eda.billingservice.dto.ConsultationCreatedEvent;
import ma.fsr.eda.billingservice.model.Projection.ConsultationProjection;
import ma.fsr.eda.billingservice.repository.ConultationProjectionRepossitory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
//
public class ConsultationEventConsumer {
    private final ConultationProjectionRepossitory repository;
    @KafkaListener(topics = "consultation.created",
            containerFactory = "consultationKafkaListenerContainerFactory",
            groupId = "billing-group")
    public void consume(ConsultationCreatedEvent event) {
        log.info("ConsultationCreatedEvent : {}", event);
        ConsultationProjection projection = new ConsultationProjection();
        projection.setConsultationId(event.getConsultationId());
        projection.setRendezVousId(event.getRendezVousId());
        projection.setDateConsultation(event.getDateConsultation());
        repository.save(projection);
    }

}


