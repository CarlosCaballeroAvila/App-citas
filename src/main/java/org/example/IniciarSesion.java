package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class IniciarSesion {
    private Stage stagePrincipal;
    public void setStagePrincipal(Stage stage) {
        this.stagePrincipal = stage;
    }

    @FXML
    private Button BotonIniciarSesion2;

    @FXML
    void AbrirVentanaPrincipal(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Pantalla principal.fxml"));
            Parent root = loader.load();

            PantallaPrincipal controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Pantalla Principal");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
