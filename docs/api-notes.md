# Atelier 5 — API Notes

## A. Endpoints

| Contrôleur            | Verbe   | Route                    | Service appelé                  | Succès | Erreurs  |
|-----------------------|---------|--------------------------|---------------------------------|--------|----------|
| AgenceController      | GET     | /api/agences             | findAll()                       | 200    | —        |
| AgenceController      | GET     | /api/agences/{id}        | findById(id)                    | 200    | 404      |
| AgenceController      | POST    | /api/agences             | create(agence)                  | 201    | 400      |
| AgenceController      | PUT     | /api/agences/{id}        | update(id, agence)              | 200    | 404, 400 |
| AgenceController      | DELETE  | /api/agences/{id}        | deleteById(id)                  | 204    | 404      |
| ClientController      | GET     | /api/clients             | findAll()                       | 200    | —        |
| ClientController      | GET     | /api/clients/{id}        | findById(id)                    | 200    | 404      |
| ClientController      | POST    | /api/clients             | create(client)                  | 201    | 400      |
| ClientController      | PUT     | /api/clients/{id}        | update(id, client)              | 200    | 404, 400 |
| ClientController      | DELETE  | /api/clients/{id}        | deleteById(id)                  | 204    | 404      |
| ContratController     | GET     | /api/contrats            | findAll()                       | 200    | —        |
| ContratController     | GET     | /api/contrats/{id}       | findById(id)                    | 200    | 404      |
| ContratController     | POST    | /api/contrats            | create(contrat)                 | 201    | 400      |
| ContratController     | PUT     | /api/contrats/{id}       | update(id, contrat)             | 200    | 404, 400 |
| ContratController     | DELETE  | /api/contrats/{id}       | deleteById(id)                  | 204    | 404      |
| EmployeController     | GET     | /api/employes            | findAll()                       | 200    | —        |
| EmployeController     | GET     | /api/employes/{id}       | findById(id)                    | 200    | 404      |
| EmployeController     | POST    | /api/employes            | create(employe)                 | 201    | 400      |
| EmployeController     | PUT     | /api/employes/{id}       | update(id, employe)             | 200    | 404, 400 |
| EmployeController     | DELETE  | /api/employes/{id}       | deleteById(id)                  | 204    | 404      |
| EquipementController  | GET     | /api/equipements         | findAll()                       | 200    | —        |
| EquipementController  | GET     | /api/equipements/{id}    | findById(id)                    | 200    | 404      |
| EquipementController  | POST    | /api/equipements         | create(equipement)              | 201    | 400      |
| EquipementController  | PUT     | /api/equipements/{id}    | update(id, equipement)          | 200    | 404, 400 |
| EquipementController  | DELETE  | /api/equipements/{id}    | deleteById(id)                  | 204    | 404      |
| MaintenanceController | GET     | /api/maintenances        | findAll()                       | 200    | —        |
| MaintenanceController | GET     | /api/maintenances/{id}   | findById(id)                    | 200    | 404      |
| MaintenanceController | POST    | /api/maintenances        | create(maintenance)             | 201    | 400      |
| MaintenanceController | PUT     | /api/maintenances/{id}   | update(id, maintenance)         | 200    | 404, 400 |
| MaintenanceController | DELETE  | /api/maintenances/{id}   | deleteById(id)                  | 204    | 404      |
| PaiementController    | GET     | /api/paiements           | findAll()                       | 200    | —        |
| PaiementController    | GET     | /api/paiements/{id}      | findById(id)                    | 200    | 404      |
| ReservationController | GET     | /api/reservations        | findAll()                       | 200    | —        |
| ReservationController | GET     | /api/reservations/{id}   | findById(id)                    | 200    | 404      |
| ReservationController | POST    | /api/reservations        | create(reservation)             | 201    | 400      |
| ReservationController | PUT     | /api/reservations/{id}   | update(id, reservation)         | 200    | 404, 400 |
| ReservationController | DELETE  | /api/reservations/{id}   | deleteById(id)                  | 204    | 404      |
| VehiculeController    | GET     | /api/vehicules           | findAll()                       | 200    | —        |
| VehiculeController    | GET     | /api/vehicules/{id}      | findById(id)                    | 200    | 404      |
| VehiculeController    | POST    | /api/vehicules           | create(vehicule)                | 201    | 400      |
| VehiculeController    | PUT     | /api/vehicules/{id}      | update(id, vehicule)            | 200    | 404, 400 |
| VehiculeController    | DELETE  | /api/vehicules/{id}      | deleteById(id)                  | 204    | 404      |

---

## B. Annotations Jackson

| Association                          | Annotation retenue                                                         | Justification                                                                                                                 |
|--------------------------------------|----------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| Contrat → paiements (OneToMany)      | `@JsonManagedReference("contrat-paiements")` côté `Contrat.paiements`     | Composition : les paiements se créent dans le JSON du contrat (cascade ALL). Jackson sérialise la liste normalement.          |
| Paiement → contrat (ManyToOne)       | `@JsonBackReference("contrat-paiements")` côté `Paiement.contrat`         | Côté inverse de la composition : Jackson ignore ce champ lors de la sérialisation pour briser la boucle infinie.              |
| Agence → employes / vehicules        | `@JsonIgnore` sur les deux collections                                     | L'employé et le véhicule désignent leur agence par un objet imbriqué ; on n'a pas besoin de sérialiser la liste côté agence.  |
| Vehicule → maintenances / reservations / equipements | `@JsonIgnore` sur les trois collections                   | Évite les boucles infinies sans complexifier la sérialisation ; ces liens seront gérés proprement avec les DTO (Chapitre 10). |
| Client → reservations               | `@JsonIgnore` sur la collection                                            | Même raison ; la réservation porte déjà le client comme objet imbriqué.                                                       |
| Reservation → contrat (OneToOne)    | `@JsonIgnore` sur `Reservation.contrat`                                    | Évite la boucle Reservation → Contrat → Reservation.                                                                          |
| Equipement → vehicules              | `@JsonIgnore` sur la collection                                            | Côté inverse du ManyToMany ; la liste n'est pas utile lors de la sérialisation d'un équipement.                               |

**Différence entre `@JsonBackReference` et `@JsonIgnore` :**
- `@JsonBackReference` fait partie d'une paire avec `@JsonManagedReference` : Jackson sérialise le côté `Managed` et ignore le côté `Back`. À la **désérialisation**, Jackson relie automatiquement l'enfant à son parent — utile pour la composition (Contrat ↔ Paiement).
- `@JsonIgnore` ignore simplement le champ des deux côtés (sérialisation et désérialisation). Convient quand la liste inverse n'est jamais envoyée ni reçue dans le JSON.

---

## C. Postman et Swagger UI

**Postman** sert à **tester** : on écrit des requêtes rejouables avec assertions sur le statut et le corps.
Exemple concret : `POST /api/contrats` avec un corps JSON contenant deux paiements → 201 Created ; puis `GET /api/paiements` → les deux paiements apparaissent sans avoir été créés séparément (cascade PERSIST). `DELETE /api/contrats/{id}` → 204 puis `GET /api/paiements/{id}` → 404 (cascade REMOVE).

**Swagger UI** sert à **documenter et explorer** : SpringDoc analyse les contrôleurs au démarrage et génère automatiquement le contrat OpenAPI. On accède à l'interface sur `/api/swagger-ui.html` et au JSON sur `/api/v3/api-docs`.
Exemple concret : les annotations `@Tag`, `@Operation`, `@ApiResponse` enrichissent chaque endpoint avec un résumé, les codes de retour et les descriptions, sans effort de rédaction manuel.

---

## D. Anomalies SonarQube for IDE

| Anomalie détectée | Règle | Correction apportée |
|---|---|---|
| `@ToString` sur `Vehicule` avec collections lazy (`maintenances`, `reservations`, `equipements`) | **S2695** — peut déclencher une `LazyInitializationException` ou des requêtes SQL involontaires hors session. | Supprimé `@ToString` de `Vehicule` ; les collections sont annotées `@JsonIgnore` ce qui suffit pour la couche web. |
| Exposition directe de l'entité JPA dans le contrôleur (ex. `Contrat` avec tous ses champs Hibernate internes visibles dans le JSON) | **S6821** — couplage fort entre la représentation HTTP et le modèle de persistance ; champs internes exposés. | Noté comme dette technique provisoire ; sera corrigé avec les DTO au Chapitre 10. |

---

## E. Questions de compréhension

**1. Quel composant reçoit toutes les requêtes et comment retrouve-t-il la méthode ?**
Le `DispatcherServlet` reçoit toutes les requêtes HTTP. Il délègue à `HandlerMapping` qui consulte la table des routes enregistrées au démarrage (issues des annotations `@RequestMapping`, `@GetMapping`, etc.) pour trouver la méthode du contrôleur correspondant au verbe + URL de la requête.

**2. Pourquoi `ContratController` dépend-il de `IContratService` et non de `ContratRepository` ni de `ContratServiceImpl` ?**
Dépendre de l'interface (`IContratService`) respecte le principe de dépendance vers les abstractions : le contrôleur ne connaît pas l'implémentation concrète ni la couche persistence. On peut changer ou mocker `ContratServiceImpl` sans toucher au contrôleur. Dépendre directement du repository court-circuiterait la couche service et ferait porter la logique métier au contrôleur.

**3. Pourquoi un POST renvoie-t-il 201 et un DELETE 204 ? Pourquoi une ressource absente donne-t-elle 404 et non 500 ?**
- 201 Created signale qu'une ressource a été **créée** (sémantique distincte du 200 qui indique une opération réussie sur une ressource existante).
- 204 No Content signale une suppression réussie **sans corps de réponse** à renvoyer.
- 404 Not Found est une erreur **cliente** (l'URL demandée ne correspond à aucune ressource). Un 500 indique une erreur **serveur** inattendue. `ResourceNotFoundException` est une exception métier prévisible traduite en 404 par `GlobalExceptionHandler` — le serveur fonctionne correctement, c'est la ressource qui est absente.

**4. Pourquoi `PaiementController` n'expose-t-il que des GET ? Quelle réponse reçoit un POST `/api/paiements` ?**
Le `Paiement` est une entité enfant du `Contrat` (composition avec `cascade = ALL`, `orphanRemoval = true`). Toute création ou suppression de paiement doit passer par le contrat pour respecter les règles de cascade. Exposer un POST sur `/api/paiements` contournerait ce mécanisme. Un `POST /api/paiements` reçoit **405 Method Not Allowed** car aucun `@PostMapping` n'est défini sur `PaiementController`.

**5. Quels risques présente l'exposition directe des entités JPA ? Pourquoi `Contrat.paiements` utilise `@JsonManagedReference` alors que `Agence.vehicules` utilise `@JsonIgnore` ?**
Risques : champs internes Hibernate exposés (proxies lazy, `hibernateLazyInitializer`), modification du modèle de persistance qui casse l'API publique, champs sensibles visibles, boucles de sérialisation JSON.

- `Contrat.paiements` utilise `@JsonManagedReference` car les paiements sont une **composition** : ils se créent et se suppriment avec le contrat (cascade ALL). Il est utile et nécessaire de les inclure dans le JSON du contrat (POST avec paiements imbriqués).
- `Agence.vehicules` utilise `@JsonIgnore` car ce lien est l'**inverse** d'une association : le véhicule désigne son agence (`@ManyToOne`), pas l'inverse. Sérialiser la liste des véhicules depuis une agence créerait une boucle (Agence → Vehicule → Agence) sans valeur ajoutée pour le client.
