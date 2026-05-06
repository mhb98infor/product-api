API REST complète de gestion de produits, développée avec
Spring Boot, JPA/Hibernate, PostgreSQL et Docker.

## 🏗️ Architecture
Client (Postman) >>ProductController(@RestController)>>
ProductService(@Service)>>ProductRepository(Spring Data JPA)>>PostgreSQL(Docker)




## 🛠️ Technologies

| Technologie      | Version  | Rôle                        |
|------------------|----------|-----------------------------|
| Java             | 21       | Langage principal            |
| Spring Boot      | 3.4.x    | Framework backend            |
| Spring Data JPA  | 3.4.x    | ORM / accès base de données  |
| Hibernate        | 6.x      | Implémentation JPA           |
| PostgreSQL       | 16       | Base de données              |
| Docker Compose   | latest   | Conteneurisation             |
| Maven            | 3.9      | Gestionnaire de dépendances  |
| Postman          | latest   | Tests des endpoints          |

## 📡 Endpoints de l'API

### Produit

| Méthode | URL                              | Description           | Statut |
|---------|----------------------------------|-----------------------|--------|
| POST    | `/api/products`                  | Créer un produit      | 201    |
| GET     | `/api/products`                  | Lister tous           | 200    |
| GET     | `/api/products/{id}`             | Trouver par ID        | 200    |
| PUT     | `/api/products/{id}`             | Modifier              | 200    |
| DELETE  | `/api/products/{id}`             | Supprimer             | 204    |
| GET     | `/api/products/category/{cat}`   | Filtrer par catégorie | 200    |
| GET     | `/api/products/search?keyword=`  | Rechercher par nom    | 200    |

## Exemples de requêtes

### Créer un produit

```http
POST /api/products
Content-Type: application/json

{
  "name": "Laptop Dell XPS",
  "price": 1299.99,
  "quantity": 15,
  "category": "Electronics"
}
```

**Réponse 201 :**
```json
{
  "id": 1,
  "name": "Laptop Dell XPS",
  "price": 1299.99,
  "quantity": 15,
  "category": "Electronics",
  "createdAt": "2024-01-15T10:30:00"
}
```

### Modifier un produit

```http
PUT /api/products/1
Content-Type: application/json

{
  "name": "Laptop Dell XPS 15",
  "price": 1399.99,
  "quantity": 12,
  "category": "Electronics"
}
```

### Supprimer un produit

```http
DELETE /api/products/1

