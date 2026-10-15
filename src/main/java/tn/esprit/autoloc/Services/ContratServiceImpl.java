package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Contrat;
import tn.esprit.autoloc.Repositories.ContratRepo;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContrat {

    private final ContratRepo contratRepo;

    @Override
    public Contrat addContrat(Contrat contrat) {
        return contratRepo.save(contrat);
    }

    @Override
    public void deleteContrat(long id) {
        contratRepo.deleteById(id);
    }

    @Override
    public List<Contrat> retrieveContrats() {
        return contratRepo.findAll();
    }

    @Override
    public Contrat retrieveById(long id) {
        return contratRepo.findById(id).get();
    }

    @Override
    public Contrat updateContrat(Contrat contrat) {
        return contratRepo.save(contrat);
    }
}