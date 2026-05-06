package com.formation.product_api.Controller;
import com.formation.product_api.entities.Product;
import com.formation.product_api.Service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/products")
// @RequestMapping("/api/products")
// Définit le préfixe d'URL pour TOUTES les méthodes
// de ce controller.
//
// Toutes les routes commencent par /api/products :
//   GET    /api/products       → findAll
//   POST   /api/products       → create
//   GET    /api/products/1     → findById
//   PUT    /api/products/1     → update
//   DELETE /api/products/1     → delete
public class ProductController {

        // ============================================================
        // Injection de dépendance par constructeur
        // (même philosophie que dans ProductService)
        // ============================================================
        private final ProductService productService;

        public ProductController(ProductService productService) {
            this.productService = productService;
        }

        // ============================================================
        //  ENDPOINT 1 — POST /api/products
        //  Créer un nouveau produit
        // ============================================================

        // @PostMapping : écoute les requêtes HTTP POST sur /api/products
        @PostMapping

        // ResponseEntity<Product> :
        // Permet de contrôler précisément la réponse HTTP :
        //   - le body (l'objet retourné, sérialisé en JSON)
        //   - le statut HTTP (200, 201, 404...)
        //   - les headers HTTP si besoin
        public ResponseEntity<Product> createProduct(

                // @RequestBody :
                // Dit à Spring de lire le body JSON de la requête HTTP
                // et de le désérialiser (convertir) en objet Product Java
                //
                // Exemple body JSON reçu :
                // {
                //   "name": "Laptop",
                //   "price": 999.99,
                //   "quantity": 10,
                //   "category": "Electronics"
                // }
                // → Spring crée un objet Product avec ces valeurs
                @RequestBody Product product) {

            // Appelle le service qui valide et sauvegarde
            Product savedProduct = productService.createProduct(product);

            // ResponseEntity.status(201).body(savedProduct)
            // Retourne HTTP 201 Created + le produit créé en JSON
            // (avec son id généré par la DB)
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedProduct);
        }

        // ============================================================
        //  ENDPOINT 2 — GET /api/products
        //  Récupérer tous les produits
        // ============================================================

        // @GetMapping : écoute les requêtes HTTP GET sur /api/products
        @GetMapping
        public ResponseEntity<List<Product>> getAllProducts() {

            List<Product> products = productService.getAllProducts();

            // ResponseEntity.ok() = HTTP 200 OK + body
            // Equivalent à ResponseEntity.status(200).body(products)
            return ResponseEntity.ok(products);
        }

        // ============================================================
        //  ENDPOINT 3 — GET /api/products/{id}
        //  Récupérer un produit par son ID
        // ============================================================

        // @GetMapping("/{id}") :
        // Écoute GET sur /api/products/1, /api/products/42, etc.
        // {id} est une variable de chemin (path variable)
        @GetMapping("/{id}")
        public ResponseEntity<Product> getProductById(

                // @PathVariable :
                // Extrait la valeur {id} de l'URL et l'injecte
                // dans le paramètre "id" de la méthode
                //
                // GET /api/products/42 → id = 42L
                // Spring convertit automatiquement String → Long
                @PathVariable Long id) {

            // Le service lance une exception si non trouvé
            // (qu'on améliorera en Partie 12)
            Product product = productService.getProductById(id);

            return ResponseEntity.ok(product);
        }

        // ============================================================
        //  ENDPOINT 4 — PUT /api/products/{id}
        //  Modifier un produit existant
        // ============================================================

        // @PutMapping("/{id}") :
        // Écoute PUT sur /api/products/1
        // PUT = remplacement complet de la ressource
        // (PATCH = modification partielle, plus avancé)
        @PutMapping("/{id}")
        public ResponseEntity<Product> updateProduct(
                @PathVariable Long id,
                @RequestBody Product productDetails) {

            // Le service vérifie l'existence et met à jour
            Product updatedProduct = productService.updateProduct(
                    id, productDetails);

            return ResponseEntity.ok(updatedProduct);
        }

        // ============================================================
        //  ENDPOINT 5 — DELETE /api/products/{id}
        //  Supprimer un produit
        // ============================================================

        // @DeleteMapping("/{id}") :
        // Écoute DELETE sur /api/products/1
        @DeleteMapping("/{id}")

        // ResponseEntity<Void> :
        // Void = pas de body dans la réponse
        // DELETE réussi → HTTP 204 No Content (pas de body)
        public ResponseEntity<Void> deleteProduct(
                @PathVariable Long id) {

            productService.deleteProduct(id);

            // HTTP 204 No Content : succès, pas de body
            return ResponseEntity.noContent().build();
        }

        // ============================================================
        //  ENDPOINTS BONUS — Recherche et filtrage
        // ============================================================

        // GET /api/products/category/{category}
        // Ex: GET /api/products/category/Electronics
        @GetMapping("/category/{category}")
        public ResponseEntity<List<Product>> getByCategory(
                @PathVariable String category) {

            List<Product> products =
                    productService.getProductsByCategory(category);
            return ResponseEntity.ok(products);
        }

        // GET /api/products/search?keyword=laptop
        // @RequestParam extrait les paramètres de query string
        // Ex: /api/products/search?keyword=lap → keyword = "lap"
        @GetMapping("/search")
        public ResponseEntity<List<Product>> searchProducts(
                @RequestParam String keyword) {

            List<Product> products =
                    productService.searchProducts(keyword);
            return ResponseEntity.ok(products);
        }
    }

