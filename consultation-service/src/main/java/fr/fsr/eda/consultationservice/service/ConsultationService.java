package fr.fsr.eda.consultationservice.service;
import fr.fsr.eda.consultationservice.dto.ConsultationDto;

import fr.fsr.eda.consultationservice.event.dto.RendezVousCreatedEvent;
import fr.fsr.eda.consultationservice.event.producer.ConsultationEventProducer;
import fr.fsr.eda.consultationservice.model.Consultation;
import fr.fsr.eda.consultationservice.model.projection.RendezVousProjection;
import fr.fsr.eda.consultationservice.repoitory.ConsultationRepository;
import fr.fsr.eda.consultationservice.repoitory.RvdProjectionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository repository;

    private final ConsultationEventProducer eventProducer;
    private final RvdProjectionRepository rvdProjectionRepository;

    public ConsultationService(ConsultationRepository repository, ConsultationEventProducer eventProducer,
                               RvdProjectionRepository rvdProjectionRepository) {
        this.repository = repository;
        this.eventProducer = eventProducer;
        this.rvdProjectionRepository = rvdProjectionRepository;
    }

    @Transactional
    public Consultation createConsultationFromRdv(RendezVousCreatedEvent event) {

        Consultation consultation = new Consultation();
        RendezVousProjection rendezVousProjection = new RendezVousProjection();
        rendezVousProjection = rvdProjectionRepository
                .findById(event.getRendezVousId())
                .orElseThrow(() -> new RuntimeException("Rendez-vous introuvable"));
        consultation.setRendezVousId(event.getRendezVousId());
        rendezVousProjection.setPatientId(event.getPatientId());
        rendezVousProjection.setMedecinId(event.getMedecinId());
        consultation.setDateConsultation(LocalDate.now());
        rendezVousProjection.setStatut("CREATED");
        Consultation saved = repository.save(consultation);
        eventProducer.publishConsultationCreated(saved);
        return consultation ;
    }

    public List<Consultation> getAll() {
        return repository.findAll();
    }
    public Consultation getById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Consultation introuvable"));
    }
}
