package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.Entities.StatutVehicule;
import tn.esprit.autoloc.Entities.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister tous les véhicules")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    public List<Vehicule> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public Vehicule findById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Valeur numérique négative")
    })
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.create(vehicule);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule modifié"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable"),
            @ApiResponse(responseCode = "400", description = "Valeur numérique négative")
    })
    public Vehicule update(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
                           @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public void deleteById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    // ── Partie I — N°1 ──────────────────────────────────────────────────────
    @GetMapping("/by-marque")
    @Operation(summary = "Partie I — Rechercher les véhicules par marque exacte")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules de cette marque")
    public List<Vehicule> findByMarque(
            @Parameter(description = "Marque exacte (ex. Toyota)") @RequestParam String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/search-marque")
    @Operation(summary = "Partie II — Rechercher les véhicules dont la marque contient une chaîne")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    public List<Vehicule> findByMarqueContaining(
            @Parameter(description = "Chaîne à rechercher dans la marque") @RequestParam String marque) {
        return vehiculeService.findByMarqueContaining(marque);
    }

    @GetMapping("/tarif-gt")
    @Operation(summary = "Partie III — Véhicules dont le tarif est supérieur à une valeur")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    public List<Vehicule> findByTarifGreaterThan(
            @Parameter(description = "Tarif minimum exclu (ex. 100)") @RequestParam BigDecimal tarif) {
        return vehiculeService.findByTarifGreaterThan(tarif);
    }

    @GetMapping("/by-marque-statut")
    @Operation(summary = "Partie IV — Véhicules d'une marque donnée ET avec un statut donné")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules correspondants")
    public List<Vehicule> findByMarqueAndStatut(
            @Parameter(description = "Marque exacte") @RequestParam String marque,
            @Parameter(description = "Statut (DISPONIBLE, LOUE, EN_MAINTENANCE)") @RequestParam StatutVehicule statut) {
        return vehiculeService.findByMarqueAndStatut(marque, statut);
    }


    @GetMapping("/disponibles-tries")
    @Operation(summary = "Partie VI — Véhicules disponibles classés par tarif croissant")
    @ApiResponse(responseCode = "200", description = "Liste triée des véhicules disponibles")
    public List<Vehicule> findDisponiblesOrderByTarif() {
        return vehiculeService.findDisponiblesOrderByTarif();
    }

   @GetMapping("/getVehiculesByAgence/{idAgence}")
   public ResponseEntity<List<Vehicule>> getVehiculesByAgence(@PathVariable Long idAgence) {
       List<Vehicule> vehicules = vehiculeService.getVehiculesByAgence(idAgence);
       return ResponseEntity.ok(vehicules);
   }
    @GetMapping("/countVehiculesByAgence")
    public ResponseEntity<List<Object[]>> countVehiculesByAgence() {
        List<Object[]> counts = vehiculeService.countVehiculesByAgence();
        return ResponseEntity.ok(counts);
    }
}
