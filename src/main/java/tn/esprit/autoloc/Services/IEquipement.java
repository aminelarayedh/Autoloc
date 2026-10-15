package tn.esprit.autoloc.Services;

import tn.esprit.autoloc.Entities.Equipement;
import java.util.List;

public interface IEquipement {
    Equipement addEquipement(Equipement equipement);
    void deleteEquipement(long id);
    List<Equipement> retrieveEquipements();
    Equipement retrieveById(long id);
    Equipement updateEquipement(Equipement equipement);
}