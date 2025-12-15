package be.condorcet.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

   /* @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/be/condorcet/javafx/view/car-catalog.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 900, 400);
        scene.getStylesheets().add(
                getClass().getResource("/be/condorcet/javafx/view/app.css").toExternalForm()
        );
        stage.setTitle("Catalogue de voitures (FXML)");
        stage.setScene(scene);
        stage.show();
    }*/

    @Override
    public void start(Stage stage) throws Exception {
        // Chargement du FXML
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/be/condorcet/javafx/view/autoparts-view.fxml")
        );

        Parent root = loader.load(); //crée tous les Label, ListView, etc.

        Scene scene = new Scene(root, 1000, 600);

        // on applique notre fichier css
        scene.getStylesheets().add(
                getClass().getResource("/be/condorcet/javafx/view/app.css").toExternalForm()
        );

        stage.setTitle("Bibliothèque – JavaFX + Spring Boot");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}