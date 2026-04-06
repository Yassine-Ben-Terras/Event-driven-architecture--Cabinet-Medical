package fr.fsr.eda.consultationservice.web;


import fr.fsr.eda.consultationservice.dto.ConsultationDto;
import fr.fsr.eda.consultationservice.event.dto.RendezVousCreatedEvent;
import fr.fsr.eda.consultationservice.model.Consultation;
import fr.fsr.eda.consultationservice.service.ConsultationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/internal/api/v1/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(ConsultationService consultationService) {

        this.consultationService = consultationService;
    }

    @GetMapping
    public List<Consultation> getAll() {
        return consultationService.getAll();
    }

    @GetMapping ("/{id}")
    public Consultation getById(@PathVariable long id) {

        return consultationService.getById(id);
    }

    @PostMapping
    public Consultation create(@RequestBody RendezVousCreatedEvent event) {
        return consultationService.createConsultationFromRdv(event);
    }

}