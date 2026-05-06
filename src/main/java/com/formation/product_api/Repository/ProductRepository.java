package com.formation.product_api.Repository;

import com.formation.product_api.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>
 {
     // Trouve tous les produits d'une catégorie donnée
     // SQL généré : SELECT * FROM products WHERE category = ?
     List<Product> findByCategory(String category);

     // Trouve les produits dont le nom contient un mot (insensible à la casse)
     // SQL généré : SELECT * FROM products WHERE LOWER(name) LIKE LOWER('%?%')
     List<Product> findByNameContainingIgnoreCase(String name);

     // Trouve les produits moins chers qu'un prix donné
     // SQL généré : SELECT * FROM products WHERE price < ?
     List<Product> findByPriceLessThan(Double price);

     // Trouve les produits entre deux prix
     // SQL généré : SELECT * FROM products WHERE price BETWEEN ? AND ?
     List<Product> findByPriceBetween(Double minPrice, Double maxPrice);

     // Vérifie si un produit avec ce nom existe déjà
     // SQL généré : SELECT count(*) > 0 FROM products WHERE name = ?
     boolean existsByName(String name);

     // Compte les produits par catégorie
     // SQL généré : SELECT COUNT(*) FROM products WHERE category = ?
     long countByCategory(String category);
 }
