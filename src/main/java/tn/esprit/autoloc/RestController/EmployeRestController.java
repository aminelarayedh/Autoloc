package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Employe;
import tn.esprit.autoloc.Services.IEmploye;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employe")
public class EmployeRestController {

    private final IEmploye employeService;

    @PostMapping("/add-employe")
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.addEmploye(employe);
    }

    @GetMapping("/retrieve-all-employes")
    public List<Employe> getAllEmployes() {
        return employeService.retrieveEmployes();
    }

    @GetMapping("/retrieve-employe/{id}")
    public Employe getEmploye(@PathVariable long id) {
        return employeService.retrieveById(id);
    }

    @DeleteMapping("/remove-employe/{id}")
    public void deleteEmploye(@PathVariable long id) {
        employeService.deleteEmploye(id);
    }

    @PutMapping("/update-employe")
    public Employe updateEmploye(@RequestBody Employe employe) {
        return employeService.updateEmploye(employe);
    }
}
