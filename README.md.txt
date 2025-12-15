# AutoParts - Application de vente de pièces automobiles

Projet individuel réalisé dans le cadre du cours de Java / Spring Boot.
Il s'agit d'une application Full Stack (Backend Spring Boot + Frontend JavaFX) permettant la gestion et la vente de pièces détachées (pneus, freins, moteur...).

## 1. Sujet Choisi
**Domaine :** E-commerce automobile.
**Objectif :** Permettre à des clients de commander des pièces, avec une gestion stricte des stocks en temps réel.

**Fonctionnalités principales :**
- Catalogue de produits classés par catégories.
- Gestion du stock : décrémentation automatique lors de la commande.
- Validation des commandes (règle métier : impossible de commander plus que le stock disponible).
- Interface d'administration (Backend) et Interface Client (JavaFX).

## 2. Modèle de Données (Entités)

L'application repose sur 5 entités principales en base de données PostgreSQL :

* **Category** (ex: Freinage, Moteur)
    * Relation : Une catégorie contient plusieurs produits (`@OneToMany`).
* **Product** (ex: Disque Bosch, Huile 5W30)
    * Attributs : Nom, Référence, Prix, Stock.
    * Relation : Appartient à une catégorie (`@ManyToOne`).
* **AppUser** (Clients/Admin)
    * Attributs : Username, Password, Role.
    * Relation : Passe plusieurs commandes (`@OneToMany`).
* **ShopOrder** (Commande globale)
    * Attributs : Date, Statut, Montant Total.
    * Relation : Appartient à un User, contient plusieurs OrderItems.
* **OrderItem** (Ligne de commande)
    * Attributs : Quantité commandée.
    * Relation : Lier à une Commande et à un Produit.

## 3. Prérequis et Installation

* Docker Desktop
* Java 21 ou 25
* Maven

## 4. Comment lancer le projet

### Étape 1 : Base de données (Docker)
Dans le dossier du backend (`autoparts-api`), ouvrez un terminal et lancez :
```bash
docker compose up -d
Cela démarre PostgreSQL sur le port 5432.

### Étape 2 : Lancer le Backend (API)
Dans le dossier autoparts-api :
./mvnw spring-boot:run

L'API sera disponible sur : http://localhost:8080.

Étape 3 : Lancer le Frontend (JavaFX)
Dans le dossier javafx-hello  :
mvn javafx:run

Une fenêtre s'ouvrira pour afficher le catalogue et passer commande.

## 5. Tests API
Une collection Postman (AutoParts.postman_collection.json) est fournie à la racine du projet pour tester les endpoints sans l'interface graphique.