# Atelier 4 — Service Notes

## A. Modes d'injection comparés

| Critère                                  | Constructeur (`@RequiredArgsConstructor`) | Attribut (`@Autowired` sur le champ) |
|------------------------------------------|-------------------------------------------|---------------------------------------|
| Champ `final` possible ?                 | ✅ Oui                                    | ❌ Non                                |
| Dépendance visible dans la signature ?   | ✅ Oui (paramètre du constructeur)         | ❌ Non (cachée dans la classe)         |
| Utilisable avec `new` hors conteneur ?   | ✅ Oui (dépendance explicitement fournie)  | ❌ Non (`null` hors conteneur)         |
| Signalé par SonarQube for IDE ?          | ❌ Non                                    | ✅ Oui (règle S6813)                  |

**Convention AutoLoc :** injection par constructeur, champs `final`, dépendance typée par interface.
`@RequiredArgsConstructor` de Lombok génère le constructeur des champs `final` ; Spring l'utilise automatiquement sans `@Autowired`.

---

## B. Services — dépendances injectées, mode et justification

| Service                | Dépendances injectées    | Mode         | Justification                                                                 |
|------------------------|--------------------------|--------------|-------------------------------------------------------------------------------|
| AgenceServiceImpl      | IAgenceRepository        | Constructeur | Champs `final`, objet toujours valide, testable sans conteneur.               |
| ClientServiceImpl      | IClientRepository        | Constructeur | Idem.                                                                         |
| ContratServiceImpl     | IContratRepository       | Constructeur | Idem. Fil rouge de l'atelier.                                                 |
| EmployeServiceImpl     | IEmployeRepository       | Constructeur | Idem.                                                                         |
| EquipementServiceImpl  | IEquipementRepository    | Constructeur | Idem.                                                                         |
| MaintenanceServiceImpl | IMaintenanceRepository   | Constructeur | Idem.                                                                         |
| PaiementServiceImpl    | IPaiementRepository      | Constructeur | Lecture seule ; création/suppression passent par ContratServiceImpl.          |
| ReservationServiceImpl | IReservationRepository   | Constructeur | Idem.                                                                         |
| VehiculeServiceImpl    | IVehiculeRepository      | Constructeur | Idem.                                                                         |

---

## C. Messages d'erreur du conteneur

**Message 1 — `NoSuchBeanDefinitionException` : bean IContratService introuvable**

Deux causes les plus probables côté `ContratServiceImpl` :
1. L'annotation `@Service` est absente → Spring ne détecte pas la classe comme bean.
2. La classe est placée hors du package de scan (`tn.esprit.autoloc`) → `@SpringBootApplication` ne la voit pas.

Correction : vérifier que `@Service` est présent et que la classe se trouve bien dans `tn.esprit.autoloc.service`.

---

**Message 2 — `NoUniqueBeanDefinitionException` : 2 beans trouvés (emailNotificateur, smsNotificateur)**

Deux corrections possibles :
1. Poser `@Primary` **sur la classe** du bean à utiliser par défaut (ex. `EmailNotificateur`) → Spring choisit ce bean en cas d'ambiguïté.
2. Poser `@Qualifier("emailNotificateur")` **sur le paramètre du constructeur** du contrôleur → Spring injecte explicitement le bean nommé.

---

**Message 3 — Dépendance circulaire entre `clientServiceImpl` et `reservationServiceImpl`**

Avec l'injection par constructeur, le conteneur doit créer A avant B et B avant A simultanément — ce qui est impossible et lève `BeanCurrentlyInCreationException` immédiatement au démarrage, sans possibilité de contournement.

Piste de conception : extraire la responsabilité commune dans un troisième service (ex. `ILienService`) dont les deux dépendent, sans se référencer mutuellement.

---

## D. Anomalies SonarQube for IDE relevées et corrigées

| Anomalie détectée | Règle | Correction apportée |
|---|---|---|
| Injection par attribut `@Autowired private IContratRepository r;` | **S6813** — champ non `final`, dépendances cachées, `null` hors conteneur. | Remplacer par injection par constructeur (`@RequiredArgsConstructor` + champ `final`). |
| `throw new RuntimeException(...)` dans `findById` au lieu d'une exception métier | **S112** — lever une exception générique masque l'intention métier et rend le diagnostic difficile. | Remplacer par `throw new ResourceNotFoundException("Contrat", id)`. |
| Import inutilisé dans un ServiceImpl (ex. import d'une classe non référencée) | **S1128** — un import inutilisé alourdit le code et peut induire en erreur. | Supprimer l'import inutilisé. |

---

## E. Questions de compréhension

**1. Où est le `new` de `ContratServiceImpl` et qui l'exécute ?**
Il n'y a aucun `new ContratServiceImpl(...)` dans le code applicatif. C'est le conteneur Spring IoC qui l'instancie au démarrage, lors de la phase d'instanciation des beans, en appelant le constructeur généré par `@RequiredArgsConstructor` et en lui fournissant le proxy `IContratRepository` créé par Spring Data.

**2. Pourquoi un contrôleur dépendra-t-il de `IContratService` et non de `ContratServiceImpl` ?**
Dépendre de l'interface découple le contrôleur de l'implémentation concrète. On peut changer ou remplacer `ContratServiceImpl` (autre implémentation, mock de test) sans toucher au contrôleur. C'est le principe de dépendance vers les abstractions.

**3. Pourquoi un service singleton doit-il rester sans état ? Exemple de bug.**
Un singleton est partagé par tous les threads simultanément. Un attribut modifiable (ex. `private Contrat contratCourant`) serait écrasé par un autre thread entre deux appels. Exemple : thread A pose `contratCourant = c1`, thread B pose `contratCourant = c2`, puis thread A lit `contratCourant` et obtient `c2` → données corrompues.

**4. Pourquoi `update` charge-t-il l'entité existante avant d'appeler `save` ?**
Passer directement l'objet reçu à `save` déclencherait un `merge` qui écraserait toutes les colonnes, y compris celles non envoyées par le client (ex. `idContrat`, la collection `paiements`). Avec `orphanRemoval`, cela viderait silencieusement la collection. Charger l'existant puis recopier uniquement les champs modifiables préserve l'intégrité.

**5. `@Component` vs `@Bean` / `@Primary` vs `@Qualifier` / `IPaiementService` en lecture seule**
- `@Component` annote une **classe** pour qu'elle soit détectée par le scan. `@Bean` annote une **méthode** dans une classe `@Configuration` pour déclarer explicitement un bean (utile pour une classe tierce non annotable).
- `@Primary` désigne un **candidat par défaut** parmi plusieurs beans du même type (posé sur la classe). `@Qualifier` fait un **choix explicite** au point d'injection (posé sur le paramètre).
- `IPaiementService` n'expose ni création, ni modification, ni suppression car le Paiement est une entité enfant du Contrat (composition) : toute modification doit passer par le Contrat pour respecter les règles de cascade et d'orphanRemoval. Exposer ces opérations sur le Paiement contournerait ces règles.
