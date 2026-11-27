package tn.esprit.autoloc.RestController;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Services.IClient;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/client")
public class ClientRestController {

    private final IClient clientService;

    @PostMapping("/add-client")
    public Client addClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @GetMapping("/retrieve-all-clients")
    public List<Client> getAllClients() {
        return clientService.retrieveClients();
    }

    @GetMapping("/retrieve-client/{id}")
    public Client getClient(@PathVariable long id) {
        return clientService.retrieveById(id);
    }

    @DeleteMapping("/remove-client/{id}")
    public void deleteClient(@PathVariable long id) {
        clientService.deleteClient(id);
    }

    @PutMapping("/update-client")
    public Client updateClient(@RequestBody Client client) {
        return clientService.updateClient(client);
    }
}
