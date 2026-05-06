package com.formation.product_api.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
// Marque cette classe comme une entité JPA
// Hibernate sait qu'il doit gérer cette classe
// et la mapper vers une table en base de données
// RÈGLES OBLIGATOIRES pour une @Entity :
//   ✓ Doit avoir un constructeur sans argument (public ou protected)
//   ✓ Doit avoir un champ @Id

@Table(name="products")
// @Table
// Spécifie le nom de la table SQL correspondante
// Sans @Table → Hibernate utilise le nom de la classe en minuscules
// Avec @Table(name = "products") → table s'appelle "products"
public class Product {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
    // @Id
    // Marque ce champ comme clé primaire de la table
     @Column(name = "id")
     private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "price", nullable = false)
    private Double price;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "category", length = 50)
    private String category;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Product() {
        // Initialise createdAt à maintenant lors de la création
        this.createdAt = LocalDateTime.now();
    }

    public Product(Long id, String name, Double price, Integer quantity, String category, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", category='" + category + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
