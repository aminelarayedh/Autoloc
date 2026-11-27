package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/paiement")
public class PaiementRestController {

    private final IPaiementService paiementService;

    @GetMapping("/retrieve-all-paiements")
    public List<Paiement> getAllPaiements() {
        return paiementService.findAll();
    }

    @GetMapping("/retrieve-paiement/{id}")
    public Paiement getPaiement(@PathVariable Long id) {
        return paiementService.findById(id);
    }
}
