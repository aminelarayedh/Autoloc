package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Maintenance;
import tn.esprit.autoloc.Services.IMaintenance;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/maintenance")
public class MaintenanceRestController {

    private final IMaintenance maintenanceService;

    @PostMapping("/add-maintenance")
    public Maintenance addMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.addMaintenance(maintenance);
    }

    @GetMapping("/retrieve-all-maintenances")
    public List<Maintenance> getAllMaintenances() {
        return maintenanceService.retrieveMaintenances();
    }

    @GetMapping("/retrieve-maintenance/{id}")
    public Maintenance getMaintenance(@PathVariable long id) {
        return maintenanceService.retrieveById(id);
    }

    @DeleteMapping("/remove-maintenance/{id}")
    public void deleteMaintenance(@PathVariable long id) {
        maintenanceService.deleteMaintenance(id);
    }

    @PutMapping("/update-maintenance")
    public Maintenance updateMaintenance(@RequestBody Maintenance maintenance) {
        return maintenanceService.updateMaintenance(maintenance);
    }
}
