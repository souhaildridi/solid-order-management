# Rapport — Correction du TP SOLID (application de commandes)

## Travail 1 — SRP

### Ex. 1.1 — Analyse de `GestionCommande`
1. **Responsabilités mélangées** dans `traiterCommande` :
   - **Calcul** du montant (`prix * quantite`) ;
   - **Politique de remise** (if/else sur le type de client) ;
   - **Persistance** (`"Enregistrement : ..."`) ;
   - **Notification** (`"Email : ..."`).

   *Problème de cohésion* : la classe regroupe des raisons de changer sans lien entre elles ; elle est difficile à tester
   (on ne peut pas calculer sans « enregistrer » et « envoyer un e-mail »), à réutiliser, et chaque modification risque de
   casser une autre responsabilité. De plus `double` est inadapté à l'argent (erreurs d'arrondi).
2. **Deux changements métier indépendants** : (a) la grille de remises change (nouveau taux, nouveau type de client) ;
   (b) le canal de notification ou le support de stockage change (SMS au lieu d'e-mail, base de données au lieu de `System.out`).
3. **Diagramme des composants à extraire**

```mermaid
flowchart LR
    GCS[GestionCommandeService] --> CALC[CalculateurCommande]
    GCS --> REPO[CommandeRepository]
    GCS --> NOTIF[NotificationService]
    CALC --> REM[StrategieRemise]
    GCS --> CMD[Commande] --> LIG[LigneCommande] --> PRD[Produit]
```
4. **Classes créées** : `Commande`, `LigneCommande`, `CalculateurCommande`, `CommandeRepository`, `NotificationService`, `GestionCommandeService`.
5. **BigDecimal + validations** : `Produit` (prix > 0, R1), `LigneCommande` (quantité > 0, R2), `Commande` (non vide).

**Résultat** : `CalculateurCommande` fonctionne sans persistance ni notification (voir `CalculateurCommandeTest`).

## Travail 2 — OCP
6. `RemiseStandard` (×1,00), `RemiseVIP` (×0,90), `RemisePremium` (×0,80).
7. `CalculateurCommande` reçoit une `StrategieRemise` par constructeur.
8. `RemisePromotionnelle` (×0,85) ajoutée **sans modifier** le calculateur.
9. **Polymorphisme** : le calculateur appelle `strategie.appliquer(montant)` sans connaître la classe concrète.
   Ajouter une remise = ajouter une classe (ouvert à l'extension) ; plus de `if/else` à modifier (fermé à la modification),
   donc pas de régression sur le code existant.

| Stratégie | Total pour 200 DT |
|---|---|
| Standard | 200 DT |
| VIP | 180 DT |
| Premium | 160 DT |
| Promotionnelle | 170 DT |

## Travail 3 — LSP et ISP

### Ex. 3.1
10. **Promesse implicite de `Produit`** : « tout produit peut calculer ses frais de livraison » (et le résultat est un montant utilisable).
11. `ProduitNumerique` lève `UnsupportedOperationException` : il **renforce la précondition / casse la postcondition** ;
    un code écrit pour `Produit` plante dès qu'on lui passe un produit numérique → substituabilité violée (LSP).
12–13. `Livrable` créée ; `ProduitPhysique implements Livrable`, `ProduitNumerique` ne l'implémente pas.
    `CalculateurCommande` ne calcule des frais que pour les `Livrable` (R8).

### Ex. 3.2 — Interface trop large `GestionProduit`
Découpée en interfaces spécialisées : `Vendable` (vendre), `Expediable` (expedier), `Telechargeable` (telecharger), `Licenciable` (genererLicence), + `Livrable`.
- `ProduitPhysique` : `Vendable`, `Livrable`, `Expediable`
- `ProduitNumerique` : `Vendable`, `Telechargeable`, `Licenciable`

Aucun produit n'implémente de méthode inutile.

## Travail 4 — DIP
Avant : `new MySQLCommandeRepository()` et `new EmailNotification()` instanciés dans le service.
Après : le service dépend de `CommandeRepository` et `NotificationService`, injectés par le constructeur.
14. `MemoireCommandeRepository` (`ConcurrentHashMap` + `AtomicLong` pour l'identifiant, R6).
15. `EmailNotification`, `SmsNotification`.
16. Assemblage dans `Main` (racine de composition).
17. Passage de `EmailNotification` à `SmsNotification` : une seule ligne changée dans `Main`, `GestionCommandeService` inchangé.
18. **Bénéfices** : tests unitaires avec faux (fake/spy) sans base ni serveur mail ; remplacement d'une technologie sans toucher
    au métier ; couplage faible, maintenance et évolution facilitées.

## Travail 5 — Tests
`mvn clean test` — couvre :

| Test | Résultat attendu | Classe de test |
|---|---|---|
| Prix positif | Commande acceptée | `ValidationTest` |
| Prix négatif | Rejetée | `ValidationTest` |
| Quantité zéro | Rejetée | `ValidationTest` |
| Commande vide | Rejetée | `ValidationTest` |
| Remise VIP / Premium / Promo / Standard | 180 / 160 / 170 / 200 | `Remise*Test`, `CalculateurCommandeTest` |
| Produit numérique | Pas de livraison physique | `CalculateurCommandeTest`, `ValidationTest` |
| Échec persistance | Aucune confirmation | `GestionCommandeServiceTest` |

Le service appelle d'abord `repository.enregistrer(...)` ; si une exception est levée, `notification.envoyer(...)` n'est jamais atteint (R7).

## Audit final SOLID

| Principe | Violation initiale | Correction | Gain |
|---|---|---|---|
| **SRP** | `GestionCommande` : calcul + remise + persistance + notification | `CalculateurCommande`, `CommandeRepository`, `NotificationService`, `GestionCommandeService` | Une raison de changer par classe ; calcul testable seul |
| **OCP** | `if/else` sur `typeClient` | `StrategieRemise` + 4 implémentations | Nouvelle remise = nouvelle classe |
| **LSP** | `ProduitNumerique.calculerFraisLivraison()` lève une exception | `Livrable` implémentée seulement par `ProduitPhysique` | Plus d'exception inattendue ; substituabilité respectée |
| **ISP** | `GestionProduit` à 4 méthodes | `Vendable`, `Expediable`, `Telechargeable`, `Licenciable`, `Livrable` | Pas de méthodes inutiles |
| **DIP** | `new MySQLCommandeRepository()`, `new EmailNotification()` dans le service | Interfaces + injection par constructeur | Service testable, technologies interchangeables |

## Diagramme UML de classes (architecture finale)

```mermaid
classDiagram
    class Produit { <<abstract>> -nom: String -prix: BigDecimal +getPrix() }
    class Livrable { <<interface>> +calculerFraisLivraison() BigDecimal }
    class Vendable { <<interface>> +vendre() }
    class Expediable { <<interface>> +expedier() }
    class Telechargeable { <<interface>> +telecharger() }
    class Licenciable { <<interface>> +genererLicence() String }
    class ProduitPhysique
    class ProduitNumerique
    Produit <|-- ProduitPhysique
    Produit <|-- ProduitNumerique
    Livrable <|.. ProduitPhysique
    Vendable <|.. ProduitPhysique
    Expediable <|.. ProduitPhysique
    Vendable <|.. ProduitNumerique
    Telechargeable <|.. ProduitNumerique
    Licenciable <|.. ProduitNumerique

    class Commande { -id: Long +getLignes() +attribuerIdentifiant(long) }
    class LigneCommande { -quantite: int +getSousTotal() BigDecimal }
    Commande "1" *-- "1..*" LigneCommande
    LigneCommande --> Produit

    class StrategieRemise { <<interface>> +appliquer(BigDecimal) BigDecimal }
    StrategieRemise <|.. RemiseStandard
    StrategieRemise <|.. RemiseVIP
    StrategieRemise <|.. RemisePremium
    StrategieRemise <|.. RemisePromotionnelle
    class CalculateurCommande { +calculerTotal(Commande) BigDecimal }
    CalculateurCommande --> StrategieRemise

    class CommandeRepository { <<interface>> +enregistrer(Commande) }
    class NotificationService { <<interface>> +envoyer(String) }
    CommandeRepository <|.. MemoireCommandeRepository
    NotificationService <|.. EmailNotification
    NotificationService <|.. SmsNotification
    class GestionCommandeService { +confirmer(Commande) }
    GestionCommandeService --> CommandeRepository
    GestionCommandeService --> NotificationService
```
(Les blocs Mermaid s'affichent sur GitHub/GitLab ou avec l'extension Mermaid de VS Code.)
