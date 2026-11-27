package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contrat")
public class ContratRestController {

    private final IContratService contratService;

    @PostMapping("/add-contrat")
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.create(contrat);
    }

    @GetMapping("/retrieve-all-contrats")
    public List<Contrat> getAllContrats() {
        return contratService.findAll();
    }

    @GetMapping("/retrieve-contrat/{id}")
    public Contrat getContrat(@PathVariable Long id) {
        return contratService.findById(id);
    }

    @DeleteMapping("/remove-contrat/{id}")
    public void deleteContrat(@PathVariable Long id) {
        contratService.deleteById(id);
    }

    @PutMapping("/update-contrat/{id}")
    public Contrat updateContrat(@PathVariable Long id, @RequestBody Contrat contrat) {
        return contratService.update(id, contrat);
    }
}
