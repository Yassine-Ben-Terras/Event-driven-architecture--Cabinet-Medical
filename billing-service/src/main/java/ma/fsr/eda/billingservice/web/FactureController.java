package ma.fsr.eda.billingservice.web;

import ma.fsr.eda.billingservice.dto.ConsultationCreatedEvent;
import ma.fsr.eda.billingservice.model.Facture;
import ma.fsr.eda.billingservice.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FactureController {

    @Autowired
    private BillingService billingService;

    @PostMapping
    public Facture create(@RequestBody ConsultationCreatedEvent event) {
        return billingService.generateFacture(event);
    }

    @GetMapping
    public List<Facture> getAll() {
        return billingService.getAll();
    }

    @GetMapping("/{id}")
    public Facture getById(@PathVariable Long id) {
    return billingService.getByID(id);

    }


}
