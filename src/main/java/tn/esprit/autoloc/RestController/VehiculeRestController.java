package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.Services.IVehicule;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/vehicule")
public class VehiculeRestController {

    private final IVehicule vehiculeService;

    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @GetMapping("/retrieve-all-vehicules")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.retrieveVehicules();
    }

    @GetMapping("/retrieve-vehicule/{id}")
    public Vehicule getVehicule(@PathVariable long id) {
        return vehiculeService.retrieveById(id);
    }

    @DeleteMapping("/remove-vehicule/{id}")
    public void deleteVehicule(@PathVariable long id) {
        vehiculeService.deleteVehicule(id);
    }

    @PutMapping("/update-vehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }
}
