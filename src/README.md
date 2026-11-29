# Gestion de comptes bancaires

Un programme Java en console qui modélise les comptes d'une banque grâce à la programmation orientée objet. Il gère des comptes courants avec découvert autorisé et des comptes épargne avec intérêts.

## Fonctionnalités

* Dépôts et retraits avec vérification des montants
* Compte courant avec découvert autorisé et frais mensuels
* Compte épargne avec application des intérêts
* Relevé de compte pour chaque type de compte
* Calcul du total des soldes et des frais de la banque

## Diagramme de classes

```mermaid
classDiagram
    class Releve {
        <<interface>>
        +genererReleve()
    }
    class CompteBancaire {
        <<abstract>>
        -String titulaire
        -int numeroCompte
        #double solde
        +deposer(double montant)
        +retirer(double montant)
        +calculerFraisMensuels() double
        +afficher()
        +genererReleve()
    }
    class CompteCourant {
        -double decouvertAutorise
        +retirer(double montant)
        +calculerFraisMensuels() double
        +afficher()
    }
    class CompteEpargne {
        -double taux
        +appliquerInterets()
        +calculerFraisMensuels() double
        +afficher()
    }
    Releve <|.. CompteBancaire
    CompteBancaire <|-- CompteCourant
    CompteBancaire <|-- CompteEpargne
```

## Lancer le programme

Le projet utilise Java 21. Depuis IntelliJ IDEA, ouvrez le projet puis lancez la classe Main.

## Ce que j'ai appris

* Encapsuler les données avec private, protected, getters et setters
* Créer une hiérarchie de classes avec l'héritage
* Redéfinir une méthode avec @Override et réutiliser la version de la classe mère avec super
* Utiliser une classe abstraite et une méthode abstraite
* Signer un contrat avec une interface
* Traiter des objets de types différents ensemble grâce au polymorphisme