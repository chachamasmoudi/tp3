# TP3 - Développement d'applications réparties
### Auteur : Aicha Masmoudi

## Objectif
Développer un serveur multi-thread capable de gérer plusieurs clients simultanément via des sockets TCP.


## Description
Le serveur accepte plusieurs connexions clients.
Chaque client reçoit un identifiant unique et peut effectuer des opérations arithmétiques (+, -, *, /) via des objets `Operation`.

## Lancement
1. Exécuter `Server.java` dans le package `server`.
2. Exécuter `ClientProcess.java` dans le package `client` (plusieurs fois pour tester le multithreading).

## Exemple de sortie
Serveur :Serveur en écoute sur le port 1234
Client 1 connecté
Entrez une opération (ex: 5 + 3)..
5 + 3
Résultat : 8.0
Client 2 connecté
Entrez une opération (ex: 5 + 3)
50 /0 
erreur envoye au client 2 :division par 0
.....
client 2 : quit 
client 2 deconnecte
