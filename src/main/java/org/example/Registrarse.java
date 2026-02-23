package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Registrarse {
    private Stage stagePrincipal;

    @FXML
    private Button BotonRegistrarseCorreo;

    public void setStagePrincipal(Stage stage) {
        this.stagePrincipal = stage;
    }

    @FXML
    void AbrirVentanaRegistrarseConCorreo(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/RegistrarseConCorreo.fxml"));
            Parent root = loader.load();

            RegistrarseConCorreo controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Registrarse con correo");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
