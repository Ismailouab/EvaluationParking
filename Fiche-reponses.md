# Fiche de réponse - Le parking intelligent

**Nom :** Ouabderrazak  
**Prénom :** Ismail

## Corrections des erreurs

| N° | Cat. | Fichier et emplacement | Cause | Correction |
|---:|:---:|---|---|---|
| 1 | C | `Main.java` – `afficherBilan()` | La méthode est appelée depuis `main()`, qui est statique, mais elle n'était pas déclarée statique. | Ajouter le mot-clé `static` à la méthode : `static void afficherBilan(Parking parking)`. |
| 2 | C | `Main.java` – `mention()` | La méthode ne retournait pas de valeur dans tous les cas. | Ajouter un `else return "fluide";` pour couvrir tous les cas. |
| 3 | C | `Voiture.java` – constructeur | Le constructeur de la classe mère `Vehicule` nécessite une immatriculation. | Ajouter `super(immatriculation);` dans le constructeur de `Voiture`. |
| 4 | L | `Moto.java` – `tarifHoraire()` | Le nom de la méthode était mal orthographié et ne correspondait pas à celui de la classe mère. | Corriger le nom en `tarifHoraire()` et ajouter `@Override`. |
| 5 | C | `Moto.java` – `toString()` | L'attribut `immatriculation` est privé dans la classe `Vehicule`. | Utiliser le getter `getImmatriculation()`. |
| 6 | L | `Ticket.java` – `prochainNumero` | Le compteur n'était pas partagé entre les différents objets Ticket. | Ajouter `static` à la déclaration : `private static int prochainNumero = 1;`. |
| 7 | C | `Ticket.java` – attribut `montant` | L'attribut était déclaré en `int` alors que le constructeur reçoit un `double`. | Remplacer `int` par `double`. |
| 8 | E | `Parking.java` – constructeur | Le tableau était créé dans une variable locale au lieu d'initialiser l'attribut de la classe. | Utiliser `this.places = new Vehicule[capacite];`. |
| 9 | E | `Parking.java` – `indexDe()` | Le programme pouvait accéder à une place vide (`null`). | Vérifier que `places[i] != null` avant d'utiliser ses méthodes. |
| 10 | L | `Parking.java` – `indexDe()` | L'opérateur `==` compare les références des chaînes de caractères et non leur contenu. | Utiliser `.equals()` pour comparer les immatriculations. |
| 11 | E | `Parking.java` – `placesLibres()` | La condition `i <= places.length` provoquait un dépassement de tableau. | Remplacer `<=` par `<`. |
| 12 | E | `Parking.java` – `jauge()` | Le compteur de la boucle `while` n'était pas incrémenté, ce qui provoquait une boucle infinie. | Ajouter `i++` à chaque tour de boucle. |
| 13 | L | `Vehicule.java` – `calculerTarif()` | La division entière pouvait sous-estimer le nombre d'heures commencées. | Utiliser `(minutes + 59) / 60` pour arrondir à l'heure supérieure. |
| 14 | L | `Vehicule.java` – `calculerTarif()` | La condition du forfait était placée après une condition qui pouvait déjà intercepter le cas concerné. | Tester le forfait avant la réduction horaire. |
| 15 | L | `Main.java` – boucle Affluence | La boucle de test ne permettait pas de vérifier le refus du véhicule supplémentaire lorsque le parking était plein. | Modifier la condition de la boucle pour tester six arrivées avec une capacité de cinq places. |

## Bonus

**Classe Camion :** Non fait

