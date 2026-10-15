package tn.esprit.autoloc.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.Entities.Paiement;
import tn.esprit.autoloc.Repositories.PaiementRepo;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiement {

    private final PaiementRepo paiementRepo;

    @Override
    public Paiement addPaiement(Paiement paiement) {
        return paiementRepo.save(paiement);
    }

    @Override
    public void deletePaiement(long id) {
        paiementRepo.deleteById(id);
    }

    @Override
    public List<Paiement> retrievePaiements() {
        return paiementRepo.findAll();
    }

    @Override
    public Paiement retrieveById(long id) {
        return paiementRepo.findById(id).get();
    }

    @Override
    public Paiement updatePaiement(Paiement paiement) {
        return paiementRepo.save(paiement);
    }
}