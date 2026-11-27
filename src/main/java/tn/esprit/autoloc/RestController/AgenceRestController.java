package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/agence")
public class AgenceRestController {

    private final IAgenceService agenceService;

    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @GetMapping("/retrieve-all-agences")
    public List<Agence> getAllAgences() {
        return agenceService.findAll();
    }

    @GetMapping("/retrieve-agence/{id}")
    public Agence getAgence(@PathVariable Long id) {
        return agenceService.findById(id);
    }

    @DeleteMapping("/remove-agence/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @PutMapping("/update-agence/{id}")
    public Agence updateAgence(@PathVariable Long id, @RequestBody Agence agence) {
        return agenceService.update(id, agence);
    }
}
