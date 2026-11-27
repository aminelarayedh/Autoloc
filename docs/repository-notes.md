# Atelier 3 — Repository Notes

## 1. Choix d'interface pour chaque repository

Package : `tn.esprit.autoloc.repository`

| Interface               | Étend                            | Justification                                                                                                |
|-------------------------|----------------------------------|--------------------------------------------------------------------------------------------------------------|
| IAgenceRepository       | JpaRepository<Agence, Long>      | CRUD complet, `findAll` renvoie une `List`, `saveAndFlush` disponible pour les tests de cohérence.           |
| IClientRepository       | JpaRepository<Client, Long>      | CRUD complet, listes, pagination disponible si nécessaire.                                                   |
| IContratRepository      | JpaRepository<Contrat, Long>     | CRUD complet, `findAll` renvoie une `List`, `saveAndFlush` disponible ; fil rouge de l'atelier.              |
| IEmployeRepository      | JpaRepository<Employe, Long>     | CRUD complet, tri et pagination disponibles pour lister les employés d'une agence.                           |
| IEquipementRepository   | JpaRepository<Equipement, Long>  | CRUD complet ; la relation ManyToMany avec Vehicule n'implique pas de repository parent spécifique.          |
| IMaintenanceRepository  | JpaRepository<Maintenance, Long> | CRUD complet ; entité enfant de Vehicule, un repository dédié facilite la lecture des maintenances.          |
| IPaiementRepository     | JpaRepository<Paiement, Long>    | Créé pour la lecture des paiements ; la création/suppression passe par le Contrat (règle de composition).    |
| IReservationRepository  | JpaRepository<Reservation, Long> | CRUD complet, nécessaire avant la création d'un Contrat (relation OneToOne Contrat → Reservation).           |
| IVehiculeRepository     | JpaRepository<Vehicule, Long>    | CRUD complet, tri par `tarifJournalier` ou `statut` utile ; `JpaRepository` offre tri + pagination intégrés. |

**Pourquoi JpaRepository pour toutes ?**
`JpaRepository<T, ID>` réunit `ListCrudRepository` + `ListPagingAndSortingRepository` + méthodes JPA
(`flush`, `saveAndFlush`, `getReferenceById`, `deleteAllInBatch`…). C'est l'interface retenue pour
AutoLoc car elle couvre tous les besoins sans écrire de méthodes supplémentaires, et `findAll`
renvoie directement une `List<T>` plutôt qu'un `Iterable<T>`.

---

## 2. Anomalies SonarQube for IDE (SonarLint) relevées et corrigées

| Anomalie détectée | Règle / explication | Correction apportée |
|---|---|---|
| `@ToString` sur `Vehicule` qui a des collections `@OneToMany` / `@ManyToMany` | **java:S2695** — générer `toString()` sur une entité avec des collections lazy peut déclencher une requête SQL non voulue ou une `LazyInitializationException` hors session. | Remplacer `@ToString` par `@ToString(exclude = {"maintenances","reservations","equipements"})` pour exclure les collections. |
| `@Id` sans `@GeneratedValue` sur 7 entités (`Client`, `Contrat`, `Employe`, `Equipement`, `Maintenance`, `Paiement`, `Reservation`, `Vehicule`) | **java:S6834** — un identifiant sans stratégie de génération oblige l'appelant à renseigner manuellement la clé, source d'erreurs et de doublons. `Agence` applique déjà `GenerationType.IDENTITY` correctement. | Ajouter `@GeneratedValue(strategy = GenerationType.IDENTITY)` sur le champ `@Id` de chaque entité concernée. |
| Import inutilisé `org.springframework.beans.factory.annotation.Autowired` dans `AgenceServiceImpl` | **java:S1128** — un import inutilisé alourdit le code. `@RequiredArgsConstructor` de Lombok génère déjà l'injection par constructeur ; `@Autowired` n'est pas nécessaire. | Supprimer la ligne `import org.springframework.beans.factory.annotation.Autowired;` dans `AgenceServiceImpl`. |

---

## 3. Notes sur la cascade et l'orphanRemoval (fil rouge Contrat ↔ Paiement)

- Les suppressions via `JpaRepository` (hérite de `CrudRepository`) **passent par le contexte
  de persistance** : la cascade `REMOVE` et `orphanRemoval` s'appliquent normalement.
- Les méthodes `deleteAllInBatch` / `deleteAllByIdInBatch` **contournent** le contexte de
  persistance : cascade et orphanRemoval ne s'appliquent **pas**. Supprimer des `Contrat` par
  cette voie laisserait des `Paiement` orphelins ou provoquerait une violation de clé étrangère.
- **Règle appliquée dans AutoLoc** : le code métier passe par le `Contrat` pour créer ou retirer
  un `Paiement` ; `IPaiementRepository` n'est utilisé qu'en lecture.

---

## 4. Comportement de save() et deleteById()

| Situation | Opération déclenchée |
|---|---|
| Identifiant `null` (entité nouvelle) | `persist` → INSERT. L'identifiant est attribué par MySQL (IDENTITY) et renseigné dans l'objet retourné. |
| Identifiant renseigné (entité existante) | `merge` → SELECT pour charger la ligne, puis UPDATE si des champs ont changé. Utiliser l'objet **retourné**, qui peut différer de celui passé en paramètre. |
| `deleteById(id)` avec id inexistant | Aucune exception levée (comportement Spring Data 3). |
