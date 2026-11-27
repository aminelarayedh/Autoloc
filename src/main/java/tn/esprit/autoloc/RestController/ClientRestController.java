package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/client")
public class ClientRestController {

    private final IClientService clientService;

    @PostMapping("/add-client")
    public Client addClient(@RequestBody Client client) {
        return clientService.create(client);
    }

    @GetMapping("/retrieve-all-clients")
    public List<Client> getAllClients() {
        return clientService.findAll();
    }

    @GetMapping("/retrieve-client/{id}")
    public Client getClient(@PathVariable Long id) {
        return clientService.findById(id);
    }

    @DeleteMapping("/remove-client/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientService.deleteById(id);
    }

    @PutMapping("/update-client/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client client) {
        return clientService.update(id, client);
    }
}
