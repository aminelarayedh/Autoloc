package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Maintenance;
import tn.esprit.autoloc.Repositories.MaintenanceRepo;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenance {

    private final MaintenanceRepo maintenanceRepo;

    @Override
    public Maintenance addMaintenance(Maintenance maintenance) {
        return maintenanceRepo.save(maintenance);
    }

    @Override
    public void deleteMaintenance(long id) {
        maintenanceRepo.deleteById(id);
    }

    @Override
    public List<Maintenance> retrieveMaintenances() {
        return maintenanceRepo.findAll();
    }

    @Override
    public Maintenance retrieveById(long id) {
        return maintenanceRepo.findById(id).get();
    }

    @Override
    public Maintenance updateMaintenance(Maintenance maintenance) {
        return maintenanceRepo.save(maintenance);
    }
}