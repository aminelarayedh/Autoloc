package tn.esprit.autoloc.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Set;

@Entity
@Table(name = "equipement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Equipement {

    @Id
    private Long idEquipement;

    private String libelle;
    @ManyToMany(mappedBy = "equipements")
    private Set<Vehicule> vehicules;
}