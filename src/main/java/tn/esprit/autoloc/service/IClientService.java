package tn.esprit.autoloc.service;

import tn.esprit.autoloc.DTO.ClientDTO;
import tn.esprit.autoloc.Entities.Client;
import java.util.List;

public interface IClientService {
    Client create(Client client);
    Client findById(Long id);
    List<Client> findAll();
    Client update(Long id, Client client);
    void deleteById(Long id);
    ClientDTO recuperClientDto(Long id);
    ClientDTO ajouterClientDto(ClientDTO clientDTO);
}
