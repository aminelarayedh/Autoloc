package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Equipement;
import tn.esprit.autoloc.service.IEquipementService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/equipement")
public class EquipementRestController {

    private final IEquipementService equipementService;

    @PostMapping("/add-equipement")
    public Equipement addEquipement(@RequestBody Equipement equipement) {
        return equipementService.create(equipement);
    }

    @GetMapping("/retrieve-all-equipements")
    public List<Equipement> getAllEquipements() {
        return equipementService.findAll();
    }

    @GetMapping("/retrieve-equipement/{id}")
    public Equipement getEquipement(@PathVariable Long id) {
        return equipementService.findById(id);
    }

    @DeleteMapping("/remove-equipement/{id}")
    public void deleteEquipement(@PathVariable Long id) {
        equipementService.deleteById(id);
    }

    @PutMapping("/update-equipement/{id}")
    public Equipement updateEquipement(@PathVariable Long id, @RequestBody Equipement equipement) {
        return equipementService.update(id, equipement);
    }
}
