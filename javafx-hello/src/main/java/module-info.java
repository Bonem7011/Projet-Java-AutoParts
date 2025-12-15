module be.condorcet.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires transitive javafx.graphics;

    // Autoriser JavaFX à accéder aux contrôleurs (FXML) via réflexion
    opens be.condorcet.javafx.view to javafx.fxml;

    // Exporter les packages pour qu'ils soient utilisables
    exports be.condorcet.javafx;
    exports be.condorcet.javafx.model;

    requires com.google.gson;

    // Permet à Gson de lire la classe Book pour créer le JSON
    opens be.condorcet.javafx.model to com.google.gson;
}