# Blog API - Projet Spring Boot (Condorcet)

## Sujet choisi

API RESTful permettant la gestion complète d’un blog moderne, développée avec Spring Boot.

Fonctionnalités principales :
- Gestion des utilisateurs (auteurs)
- Création et gestion d’articles (posts)
- Commentaires sur les articles
- Catégorisation et étiquetage des articles

Le projet respecte les exigences :
- **5 entités minimum**
- Relations `@OneToMany` / `@ManyToOne`
- Au moins une `@ManyToMany` (ici deux : Post ↔ Category et Post ↔ Tag)

## Diagramme de classes

```mermaid
classDiagram
    class User {
        +Long id
        +String username
        +String email
        +String name
    }
    class Post {
        +Long id
        +String title
        +String content
        +LocalDateTime createdAt
    }
    class Comment {
        +Long id
        +String text
        +LocalDateTime createdAt
    }
    class Category {
        +Long id
        +String name
        +String description
    }
    class Tag {
        +Long id
        +String name
    }

    User "1" --> "0..*" Post : writes
    User "1" --> "0..*" Comment : writes
    Post "1" --> "0..*" Comment : has
    Comment --> "1" Post : belongs to
    Comment --> "1" User : written by
    Post --> "1" User : written by

    Post "0..*" --> "0..*" Category : categorized in
    Post "0..*" --> "0..*" Tag : tagged with
```
## Technologies utilisées

• Spring Boot 3.x  
• Spring Data JPA  
• PostgreSQL (Docker Compose)  
• Maven  
• Lombok (optionnel)  
• Postman  

---

## Lancement du projet

### Prérequis
- Java 17 ou supérieur  
- Maven  
- Docker et Docker Compose  
- Git  

### Démarrage

Clonage du projet :

    git clone https://github.com/SafouaneHaddadi/blog-api-condorcet.git
    cd blog-api-condorcet

Lancement de la base de données PostgreSQL :

    docker-compose up -d

Lancement de l’application Spring Boot :

    ./mvnw spring-boot:run

ou

    mvn spring-boot:run

Application accessible à l’adresse :

    http://localhost:8080

---

## Endpoints principaux

### Users
- GET /api/users  
- POST /api/users  
- GET /api/users/{id}  
- PUT /api/users/{id}  
- DELETE /api/users/{id}  

---

### Posts
- GET /api/posts  
- POST /api/posts  
- GET /api/posts/{id}  
- PUT /api/posts/{id}  
- DELETE /api/posts/{id}  
- POST /api/posts/{id}/comments  

---

### Categories & Tags
- GET /api/categories  
- GET /api/tags  

---

## Tester l’API avec Postman

Une collection Postman est fournie dans le projet :

    blog-api.postman_collection.json

### Contenu de la collection

Users  
/api/users  
- création  
- lecture  
- modification  
- suppression  

Posts  
/api/posts  
- création  
- modification  
- suppression  
- ajout et suppression de catégories  
- ajout et suppression de tags  

Comments  
/api/comments  
- ajout de commentaires  

Categories et Tags  
/api/categories  
/api/tags  

### Important

L’application Spring Boot et la base de données PostgreSQL doivent être lancées avant d’exécuter les requêtes Postman.

---

##  Structure du projet

    blog-api-condorcet
    ├── src
    │   └── main
    │       ├── java/com/example/blogapi
    │       │   ├── entity
    │       │   ├── repository
    │       │   ├── service
    │       │   └── controller
    │       └── resources
    │           ├── application.yml
    │           └── data.sql
    ├── docker-compose.yml
    ├── pom.xml
    └── README.md

---

## Fonctionnalités implémentées

✔ CRUD complet  
✔ Relations JPA correctement configurées  
✔ Tables de jointure ManyToMany  
✔ Validation des données  
✔ Gestion des erreurs  
✔ Dates automatiques  

## Contexte
Projet réalisé dans le cadre du cours de Programmation Avancée - BAC3 Informatique
