package be.condorcet.javafx.service;

import be.condorcet.javafx.model.Product;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ProductApiService {

    // URL de ton Backend Autoparts
    private static final String API_URL = "http://localhost:8080/api/products";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    // Charger les produits (GET)
    public void loadProductsAsync(Consumer<ObservableList<Product>> onSuccess, Runnable onError) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .GET()
                .build();

        client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(HttpResponse::body)
                .thenAccept(json -> {
                    try {
                        List<Product> list = gson.fromJson(json, new TypeToken<List<Product>>(){}.getType());
                        Platform.runLater(() -> onSuccess.accept(FXCollections.observableArrayList(list)));
                    } catch (Exception e) {
                        Platform.runLater(onError);
                    }
                })
                .exceptionally(ex -> {
                    Platform.runLater(onError);
                    return null;
                });
    }

    // Modifier un produit (PUT) - pour changer le stock ou le prix
    public CompletableFuture<Void> updateProductAsync(Product product) {
        // Attention: pour simplifier, on n'envoie pas la catégorie ici, 
        // le backend devra gérer le fait qu'elle soit null ou tu devras l'ajouter au modèle si besoin.
        String jsonBody = gson.toJson(product);
        String url = API_URL + "/" + product.getId(); // On suppose que le backend a un PUT /api/products/{id}

        // Si ton backend n'a pas de PUT /id, tu devras peut-être adapter. 
        // Pour l'instant, testons l'affichage.
        
        // Note: Si tu n'as pas codé le PUT dans le backend ProductController, 
        // l'affichage marchera mais pas la modification.
        
        return CompletableFuture.completedFuture(null); // On laisse vide pour l'instant pour éviter les erreurs 405
    }

    // ... code existant ...

    // URL pour les commandes
    private static final String ORDER_API_URL = "http://localhost:8080/api/orders";

    // Petite classe pour le JSON de commande (DTO)
    public static class OrderRequest {
        public int quantity;
        public Long productId;

        public OrderRequest(int quantity, Long productId) {
            this.quantity = quantity;
            this.productId = productId;
        }
    }

    // Méthode pour commander
    public CompletableFuture<Void> placeOrderAsync(Long userId, int quantity, Product product) {
        // On crée une liste avec un seul article pour simplifier
        List<OrderRequest> items = List.of(new OrderRequest(quantity, product.getId()));
        
        String jsonBody = gson.toJson(items);
        String url = ORDER_API_URL + "/" + userId; // ex: /api/orders/1

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        return client.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(response -> {
                    if (response.statusCode() != 200 && response.statusCode() != 201) {
                        // Si erreur (ex: Stock insuffisant), on lance une exception
                        throw new RuntimeException("Erreur Backend (" + response.statusCode() + ") : " + response.body());
                    }
                });
    }
}