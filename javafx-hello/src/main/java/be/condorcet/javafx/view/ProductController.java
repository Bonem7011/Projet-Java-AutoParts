package be.condorcet.javafx.view;

import be.condorcet.javafx.model.Product;
import be.condorcet.javafx.service.ProductApiService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;

public class ProductController implements Initializable {

    @FXML private ListView<Product> productListView;
    @FXML private TextField nameField;
    @FXML private TextField stockField;
    @FXML private TextField priceField;
    @FXML private TextField quantityField; // Nouveau champ
    @FXML private Label messageLabel;

    private final ProductApiService apiService = new ProductApiService();
    private Product selectedProduct;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        onRefresh();

        // Quand on clique sur la liste
        productListView.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                selectedProduct = newVal;
                nameField.setText(newVal.getName());
                stockField.setText(String.valueOf(newVal.getStock()));
                priceField.setText(newVal.getPrice() + " €");
                messageLabel.setText("Produit sélectionné : " + newVal.getName());
            }
        });
    }

    @FXML
    public void onRefresh() {
        messageLabel.setText("Actualisation...");
        apiService.loadProductsAsync(
            products -> {
                productListView.setItems(products);
                messageLabel.setText("Catalogue mis à jour.");
            },
            () -> messageLabel.setText("Erreur de connexion au serveur.")
        );
    }

    @FXML
    private void onOrder() {
        if (selectedProduct == null) {
            messageLabel.setText("Veuillez sélectionner un produit !");
            return;
        }

        try {
            int qty = Integer.parseInt(quantityField.getText());
            if (qty <= 0) {
                messageLabel.setText("La quantité doit être positive !");
                return;
            }

            // On simule l'utilisateur ID 1 (Jean Dupont)
            Long userId = 1L; 

            messageLabel.setText("Envoi de la commande...");
            
            apiService.placeOrderAsync(userId, qty, selectedProduct)
                .thenRun(() -> javafx.application.Platform.runLater(() -> {
                    messageLabel.setText("Commande validée ! Stock mis à jour.");
                    quantityField.clear();
                    onRefresh(); // On recharge pour voir le stock baisser !
                }))
                .exceptionally(ex -> {
                    javafx.application.Platform.runLater(() -> 
                        messageLabel.setText("Erreur : " + ex.getCause().getMessage())
                    );
                    return null;
                });

        } catch (NumberFormatException e) {
            messageLabel.setText("Entrez un nombre valide pour la quantité.");
        }
    }
}