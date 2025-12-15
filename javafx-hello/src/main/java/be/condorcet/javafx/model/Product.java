package be.condorcet.javafx.model;

public class Product {
    private Long id;
    private String name;       // Ex: "Plaquettes Bosch"
    private String reference;  // Ex: "BRK-001"
    private double price;
    private int stock;

    // Constructeurs
    public Product() {}

    public Product(Long id, String name, String reference, double price, int stock) {
        this.id = id;
        this.name = name;
        this.reference = reference;
        this.price = price;
        this.stock = stock;
    }

    // Getters et Setters obligatoires
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    @Override
    public String toString() {
        return name + " (" + reference + ") - " + price + " € [Stock: " + stock + "]";
    }
}