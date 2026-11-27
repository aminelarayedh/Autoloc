package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.Services.IEquipement;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/equipement")
public class EquipementRestController {

    private final IEquipement equipementService;

    @PostMapping("/add-equipement")
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.addEquipement(equipement);
    }

    @GetMapping("/retrieve-all-equipements")
    public List<Equipement> getAllEquipements() {
        return equipementService.retrieveEquipements();
    }

    @GetMapping("/retrieve-equipement/{id}")
    public Equipement getEquipement(@PathVariable long id) {
        return equipementService.retrieveById(id);
    }

    @DeleteMapping("/remove-equipement/{id}")
    public void deleteEquipement(@PathVariable long id) {
        equipementService.deleteEquipement(id);
    }

    @PutMapping("/update-equipement")
    public Equipement updateEquipement(@RequestBody Equipement equipement) {
        return equipementService.updateEquipement(equipement);
    }
}
