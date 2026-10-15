package tn.esprit.autoloc.Services;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Agence;
import tn.esprit.autoloc.Repositories.AgenceRepo;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgence {

    private final AgenceRepo agenceRepo;

    @Override
    public Agence addAgence(Agence agence) {
        return agenceRepo.save(agence);
    }

    @Override
    public void deleteAgence(long id) {
        agenceRepo.deleteById(id);
    }

    @Override
    public List<Agence> retrieveAgences() {
        return  agenceRepo.findAll();
    }

    @Override
    public Agence retrieveById(long id) {
        return  agenceRepo.findById(id).get();
    }

    @Override
    public Agence updateAgence(Agence agence) {
        return  agenceRepo.save(agence);
    }
}
