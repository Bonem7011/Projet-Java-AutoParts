package be.condorcet.autoparts.controller;

import be.condorcet.autoparts.model.*;
import be.condorcet.autoparts.repository.*;
import be.condorcet.autoparts.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;
    private final ProductRepository productRepository; // On a besoin de ça pour retrouver le produit

    public OrderController(OrderService service, ProductRepository productRepository) {
        this.service = service;
        this.productRepository = productRepository;
    }

    // --- 1. La petite classe magique (DTO) pour recevoir le JSON proprement ---
    // Spring va remplir ça très facilement sans s'embrouiller
    public static class OrderRequest {
        public int quantity;
        public Long productId; // On demande juste l'ID, pas l'objet entier
    }

    // --- 2. La méthode modifiée ---
    @PostMapping("/{userId}")
    public ResponseEntity<?> placeOrder(@PathVariable Long userId, @RequestBody List<OrderRequest> requestItems) {
        try {
            // On doit convertir notre "OrderRequest" simple en vrai "OrderItem" complexe
            List<OrderItem> realItems = new ArrayList<>();

            for (OrderRequest req : requestItems) {
                // On vérifie que la quantité est là
                if (req.quantity <= 0) {
                    return ResponseEntity.badRequest().body("La quantité doit être positive !");
                }

                // On cherche le vrai produit en base de données
                Product product = productRepository.findById(req.productId)
                        .orElseThrow(() -> new RuntimeException("Produit introuvable ID: " + req.productId));

                // On crée le vrai objet
                OrderItem item = new OrderItem();
                item.setQuantity(req.quantity);
                item.setProduct(product);
                
                realItems.add(item);
            }

            // On lance la commande avec les vrais objets
            ShopOrder order = service.createOrder(userId, realItems);
            return ResponseEntity.ok(order);

        } catch (Exception e) {
            e.printStackTrace(); // Affiche l'erreur dans la console VS Code pour t'aider
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }
}