# JEE 2 TP 11 - Ecommerce Application

Application complète (backend + frontend) permettant la gestion des catégories et produits.

## Structure du Projet

```
.
├── backend/          # Application Spring Boot
└── frontend/         # Application Angular
```

## Partie 1 : Backend Spring Boot

### Prérequis
- Java 17 ou supérieur
- Maven 3.6+
- MySQL 8.0+

### Configuration

1. Créer une base de données MySQL :
```sql
CREATE DATABASE ecommerce_db;
```

2. Configurer les paramètres de connexion dans `backend/src/main/resources/application.properties` :
```properties
spring.datasource.username=root
spring.datasource.password=votre_mot_de_passe
```

### Installation et Exécution

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Le backend sera accessible sur `http://localhost:8080`

### API Endpoints

#### Categories
- `GET /api/categories` - Liste toutes les catégories
- `GET /api/categories/{id}` - Récupère une catégorie par ID
- `POST /api/categories` - Crée une nouvelle catégorie
- `PUT /api/categories/{id}` - Met à jour une catégorie
- `DELETE /api/categories/{id}` - Supprime une catégorie

#### Products
- `GET /api/products` - Liste tous les produits
- `GET /api/products/{id}` - Récupère un produit par ID
- `GET /api/products/category/{id}` - Liste les produits d'une catégorie
- `POST /api/products` - Crée un nouveau produit
- `PUT /api/products/{id}` - Met à jour un produit
- `DELETE /api/products/{id}` - Supprime un produit

## Partie 2 : Frontend Angular

### Prérequis
- Node.js 18+ et npm

### Installation

```bash
cd frontend
npm install
```

### Exécution

```bash
npm start
```

L'application sera accessible sur `http://localhost:4200`

### Routes

- `/products` - Liste des produits (page par défaut)
- `/products/add` - Formulaire d'ajout de produit
- `/products/edit/:id` - Formulaire d'édition de produit
- `/categories` - Liste des catégories
- `/categories/add` - Formulaire d'ajout de catégorie
- `/categories/edit/:id` - Formulaire d'édition de catégorie

## Fonctionnalités

### Gestion des Catégories
- Affichage de la liste des catégories (nom, description)
- Ajout d'une nouvelle catégorie
- Modification d'une catégorie existante
- Suppression d'une catégorie

### Gestion des Produits
- Affichage de la liste des produits (nom, prix en MAD, stock, catégorie)
- Ajout d'un nouveau produit avec sélection de catégorie
- Modification d'un produit existant
- Suppression d'un produit

## Technologies Utilisées

### Backend
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL Connector
- Maven

### Frontend
- Angular 17
- TypeScript
- RxJS
- Angular Forms (Reactive Forms)

