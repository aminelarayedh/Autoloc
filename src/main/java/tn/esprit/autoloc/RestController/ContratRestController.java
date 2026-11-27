package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.Services.IContrat;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contrat")
public class ContratRestController {

    private final IContrat contratService;

    @PostMapping("/add-contrat")
    public Contrat addContrat(@RequestBody Contrat contrat) {
        return contratService.addContrat(contrat);
    }

    @GetMapping("/retrieve-all-contrats")
    public List<Contrat> getAllContrats() {
        return contratService.retrieveContrats();
    }

    @GetMapping("/retrieve-contrat/{id}")
    public Contrat getContrat(@PathVariable long id) {
        return contratService.retrieveById(id);
    }

    @DeleteMapping("/remove-contrat/{id}")
    public void deleteContrat(@PathVariable long id) {
        contratService.deleteContrat(id);
    }

    @PutMapping("/update-contrat")
    public Contrat updateContrat(@RequestBody Contrat contrat) {
        return contratService.updateContrat(contrat);
    }
}
