package com.formation.product_api.Service;

import com.formation.product_api.Repository.ProductRepository;
import com.formation.product_api.entities.Product;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public Product createProduct(Product product) {
        // Règle métier : vérifier que le nom n'existe pas déjà
        if (productRepository.existsByName(product.getName())) {
            throw new RuntimeException(
                    "Un produit avec le nom '"
                            + product.getName()
                            + "' existe déjà."
            );
        }
        // Règle métier : le prix doit être positif
        if (product.getPrice() <= 0) {
            throw new RuntimeException("Le prix doit être supérieur à 0.");
        }

        // Règle métier : la quantité ne peut pas être négative
        if (product.getQuantity() < 0) {
            throw new RuntimeException("La quantité ne peut pas être négative.");
        }

        // save() → INSERT en DB, retourne le produit avec son id généré
        return productRepository.save(product);
    }
    // RÉCUPÉRER TOUS LES PRODUITS
    // ============================================================
    public List<Product> getAllProducts() {
        // findAll() → SELECT * FROM products
        return productRepository.findAll();
    }
    // RÉCUPÉRER UN PRODUIT PAR ID
    // ============================================================
    public Product getProductById(Long id) {
        // findById() retourne Optional<Product>
        // orElseThrow() : si absent → lève l'exception
        // Si présent → retourne le Product directement
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Produit non trouvé avec l'id : " + id
                ));
    }
    // MODIFIER UN PRODUIT
    // ============================================================
    public Product updateProduct(Long id, Product productDetails) {
        // 1. Vérifier que le produit existe
        Product existingProduct = getProductById(id);
        // Si non trouvé → getProductById lance déjà l'exception

        // 2. Mettre à jour uniquement les champs modifiables
        existingProduct.setName(productDetails.getName());
        existingProduct.setPrice(productDetails.getPrice());
        existingProduct.setQuantity(productDetails.getQuantity());
        existingProduct.setCategory(productDetails.getCategory());
        // Note : on ne modifie PAS createdAt (c'est voulu)

        // 3. save() avec un id existant → UPDATE en DB
        return productRepository.save(existingProduct);
    }

    // SUPPRIMER UN PRODUIT
    // ============================================================
    public void deleteProduct(Long id) {
        // Vérifier d'abord que le produit existe
        // (évite une suppression silencieuse d'un ID inexistant)
        Product product = getProductById(id);

        // deleteById() → DELETE FROM products WHERE id = ?
        productRepository.deleteById(product.getId());
    }

    // ============================================================
    // MÉTHODES SUPPLÉMENTAIRES (utilisant nos query methods)
    // ============================================================

    // Trouver par catégorie
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // Rechercher par nom
    public List<Product> searchProducts(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }
}
