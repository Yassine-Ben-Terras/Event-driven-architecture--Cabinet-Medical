package ma.fsr.eda.billingservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import ma.fsr.eda.billingservice.dto.ConsultationCreatedEvent;
import ma.fsr.eda.billingservice.event.producer.BillingEventProducer;
import ma.fsr.eda.billingservice.model.Facture;
import ma.fsr.eda.billingservice.repository.FactureRepository;
import org.springframework.cloud.client.loadbalancer.reactive.LoadBalancerRetryPolicy;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService {
    private final FactureRepository repository;
    private final BillingEventProducer eventProducer;
    private final LoadBalancerRetryPolicy.Factory factory;

    @Transactional
    public Facture generateFacture(ConsultationCreatedEvent event) {
        Facture facture = new Facture();

        try {
            facture.setConsultationId(event.getConsultationId());
            facture.setPatientId(event.getPatientId());
            facture.setMontant(200.0); //Exemple montant fixe
            facture.setStatut("CREATED");
            facture.setDateCreation(LocalDate.now());

            Facture saved = repository.save(facture);

            eventProducer.publishFactureCreated(saved);

        } catch (Exception e) {
            eventProducer.publishFactureFailed(
                    event.getConsultationId(),
                    "Erreur génération facture"
            );
            throw e;
        }
        return facture ;
    }

    public Facture getByID(Long id) {
    return repository.findById(id.toString())
            .orElseThrow(() ->
                    new RuntimeException("Facture introuvable : id = " + id)
            );
    }

    public List<Facture> getAll(){
        return repository.findAll();
    }
}