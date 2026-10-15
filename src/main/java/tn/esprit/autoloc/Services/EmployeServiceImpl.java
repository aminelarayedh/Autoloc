package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Employe;
import tn.esprit.autoloc.Repositories.EmployeRepo;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmploye {

    private final EmployeRepo employeRepo;

    @Override
    public Employe addEmploye(Employe employe) {
        return employeRepo.save(employe);
    }

    @Override
    public void deleteEmploye(long id) {
        employeRepo.deleteById(id);
    }

    @Override
    public List<Employe> retrieveEmployes() {
        return employeRepo.findAll();
    }

    @Override
    public Employe retrieveById(long id) {
        return employeRepo.findById(id).get();
    }

    @Override
    public Employe updateEmploye(Employe employe) {
        return employeRepo.save(employe);
    }
}