package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.Services.IPaiement;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/paiement")
public class PaiementRestController {

    private final IPaiement paiementService;

    @PostMapping("/add-paiement")
    public Paiement addPaiement(@RequestBody Paiement paiement) {
        return paiementService.addPaiement(paiement);
    }

    @GetMapping("/retrieve-all-paiements")
    public List<Paiement> getAllPaiements() {
        return paiementService.retrievePaiements();
    }

    @GetMapping("/retrieve-paiement/{id}")
    public Paiement getPaiement(@PathVariable long id) {
        return paiementService.retrieveById(id);
    }

    @DeleteMapping("/remove-paiement/{id}")
    public void deletePaiement(@PathVariable long id) {
        paiementService.deletePaiement(id);
    }

    @PutMapping("/update-paiement")
    public Paiement updatePaiement(@RequestBody Paiement paiement) {
        return paiementService.updatePaiement(paiement);
    }
}
