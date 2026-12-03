# Exercice Web Services SOAP

Projet Java de gestion de comptes bancaires avec JAX-WS.

## Organisation
- `Main/` : démarrage et publication du serveur.
- `clientWS/` : client SOAP Java.
- `ws/` : interface et implémentation du service.
- `ws/entities/` : classe métier `Compte`.

## Opérations
1. `conversionEuroEnDH` : conversion d'un montant EUR en DH (taux de démonstration : 1 EUR = 10,80 DH).
2. `consulterCompte` : recherche d'un compte par son code.
3. `listeComptes` : retourne la liste des comptes.

## Exécution
JDK 8 est recommandé pour ce TP utilisant les packages `javax.*`.

1. Ajouter les dossiers au projet Java et configurer les bibliothèques JAX-WS.
2. Exécuter `Main/ServerJWS.java`.
3. Ouvrir `http://localhost:9191/banque?wsdl` dans un navigateur.
4. Importer l'adresse WSDL dans SoapUI et tester les opérations.
5. Démarrer le client `clientWS/ClientSOAP.java` pendant que le serveur fonctionne.

Les comptes et le taux de change sont des données de démonstration.