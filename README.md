# TP11 – Spring Data REST

## Objectif
Exposer automatiquement des ressources REST à partir des dépôts Spring Data JPA, avec une base H2, des représentations HAL et des liens entre clients et comptes.

## Fonctionnalités
- Entités JPA `Compte` (id, solde, dateCreation, type) et `Client` (id, nom, email).
- Association plusieurs comptes vers un client.
- Dépôts REST sous `/api`, sans contrôleur CRUD manuel.
- Projections `compteDetails` et `clientDetails`.
- Identifiants exposés, pagination et tri, recherche par type.
- Jeu de trois comptes et deux clients de démonstration.

## Exécution
Java 17 ou 21, Maven, puis :
```powershell
.\mvnw.cmd spring-boot:run
```
Le serveur écoute sur 8082. Arrêter le serveur TP10 avant de démarrer TP11, car ils utilisent le même port.

## Requêtes de vérification

| URL locale (GET) | Fonction |
|---|---|
| http://localhost:8082/api | Ressources |
| http://localhost:8082/api/comptes | Comptes, liens HAL |
| http://localhost:8082/api/comptes/1?projection=compteDetails | Projection |
| http://localhost:8082/api/comptes?page=0&size=2&sort=solde,desc | Pagination et tri |
| http://localhost:8082/api/clients | Liste des clients |
| http://localhost:8082/api/clients/1/comptes | Comptes d'un client |
| http://localhost:8082/api/comptes/1/client?projection=clientDetails | Client d'un compte |
| http://localhost:8082/api/comptes/search/byType?type=EPARGNE | Recherche |
| http://localhost:8082/h2-console | Console H2 |

JDBC URL : `jdbc:h2:mem:banque_tp11`, utilisateur `sa`, mot de passe vide.

## Tests
```powershell
.\mvnw.cmd test
```
Le test MockMvc vérifie les ressources, les associations, la projection et la recherche. La dépendance Spring Data REST doit être récupérée lors du premier lancement ; la compilation n'a pas pu être vérifiée en mode hors ligne. Les captures sont donc à prendre après lancement réel.


## État de vérification

Voir [RESULTATS.md](RESULTATS.md).

## Capture d'écran

Capture du code source. La compilation et les captures des endpoints restent à vérifier après téléchargement des dépendances.

![Extrait du code source — repository Spring Data REST](screenshots/code-repository.png)