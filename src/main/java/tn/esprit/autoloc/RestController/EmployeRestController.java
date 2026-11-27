package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Employe;
import tn.esprit.autoloc.service.IEmployeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employe")
public class EmployeRestController {

    private final IEmployeService employeService;

    @PostMapping("/add-employe")
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.create(employe);
    }

    @GetMapping("/retrieve-all-employes")
    public List<Employe> getAllEmployes() {
        return employeService.findAll();
    }

    @GetMapping("/retrieve-employe/{id}")
    public Employe getEmploye(@PathVariable Long id) {
        return employeService.findById(id);
    }

    @DeleteMapping("/remove-employe/{id}")
    public void deleteEmploye(@PathVariable Long id) {
        employeService.deleteById(id);
    }

    @PutMapping("/update-employe/{id}")
    public Employe updateEmploye(@PathVariable Long id, @RequestBody Employe employe) {
        return employeService.update(id, employe);
    }
}
