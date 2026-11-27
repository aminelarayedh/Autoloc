package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Services.IAgence;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/agence")
public class AgenceRestController {

    private final IAgence agenceService;

    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.addAgence(agence);
    }

    @GetMapping("/retrieve-all-agences")
    public List<Agence> getAllAgences() {
        return agenceService.retrieveAgences();
    }

    @GetMapping("/retrieve-agence/{id}")
    public Agence getAgence(@PathVariable long id) {
        return agenceService.retrieveById(id);
    }

    @DeleteMapping("/remove-agence/{id}")
    public void deleteAgence(@PathVariable long id) {
        agenceService.deleteAgence(id);
    }

    @PutMapping("/update-agence")
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.updateAgence(agence);
    }
}
