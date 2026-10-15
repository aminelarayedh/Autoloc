package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Client;
import tn.esprit.autoloc.Repositories.ClientRepo;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient {

    private final ClientRepo clientRepo;

    @Override
    public Client addClient(Client client) {
        return clientRepo.save(client);
    }

    @Override
    public void deleteClient(long id) {
        clientRepo.deleteById(id);
    }

    @Override
    public List<Client> retrieveClients() {
        return clientRepo.findAll();
    }

    @Override
    public Client retrieveById(long id) {
        return clientRepo.findById(id).get();
    }

    @Override
    public Client updateClient(Client client) {
        return clientRepo.save(client);
    }
}