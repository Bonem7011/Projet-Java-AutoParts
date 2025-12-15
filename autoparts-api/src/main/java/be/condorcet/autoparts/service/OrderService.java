package be.condorcet.autoparts.service;

import be.condorcet.autoparts.model.*;
import be.condorcet.autoparts.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final ProductRepository productRepo;
    private final ShopOrderRepository orderRepo;
    private final AppUserRepository userRepo;

    public OrderService(ProductRepository productRepo, ShopOrderRepository orderRepo, AppUserRepository userRepo) {
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    @Transactional // Si ça plante, on annule tout
    public ShopOrder createOrder(Long userId, List<OrderItem> items) {
        // 1. Trouver l'utilisateur
        AppUser user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // 2. Créer la commande vide
        ShopOrder order = new ShopOrder();
        order.setUser(user);
        order.setStatus("PAID");

        BigDecimal total = BigDecimal.ZERO;

        // 3. Traiter chaque article
        for (OrderItem item : items) {
            // Trouver le produit en base
            Product product = productRepo.findById(item.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Produit introuvable ID: " + item.getProduct().getId()));

            // VÉRIFICATION DU STOCK (Règle métier)
            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Stock insuffisant pour : " + product.getName());
            }

            // Décrémenter le stock
            product.setStock(product.getStock() - item.getQuantity());
            productRepo.save(product);

            // Calcul du prix
            BigDecimal linePrice = product.getPrice().multiply(new BigDecimal(item.getQuantity()));
            total = total.add(linePrice);

            // Lier l'item à la commande
            item.setShopOrder(order);
            item.setProduct(product); // On remet le produit chargé depuis la base
            order.getItems().add(item);
        }

        order.setTotalAmount(total);
        return orderRepo.save(order);
    }
}