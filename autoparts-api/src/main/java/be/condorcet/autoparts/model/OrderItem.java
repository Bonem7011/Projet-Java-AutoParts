package be.condorcet.autoparts.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class OrderItem {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "shop_order_id")
    @JsonIgnore
    private ShopOrder shopOrder;

    public OrderItem() {}
    
    public OrderItem(int quantity, Product product) {
        this.quantity = quantity;
        this.product = product;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public ShopOrder getShopOrder() { return shopOrder; }
    public void setShopOrder(ShopOrder shopOrder) { this.shopOrder = shopOrder; }
}