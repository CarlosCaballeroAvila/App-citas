package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Mensajes {
    private Stage stagePrincipal;
    public void setStagePrincipal(Stage stage) {
        this.stagePrincipal = stage;
    }

    @FXML
    private Button BotonNotificacionesM;

    @FXML
    private Button BotonPantallaPrincipalM;

    @FXML
    private Button BotonPefilUsuario;

    @FXML
    void AbrirVentanaInteresadosEnTi(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/interesados en ti.fxml"));
            Parent root = loader.load();

            Stage ventanaInteresados = new Stage();
            ventanaInteresados.setTitle("Interesados en ti");
            ventanaInteresados.setScene(new Scene(root));
            ventanaInteresados.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void AbrirVentanaPerfilUsuario(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/perfil_usuario.fxml"));
            Parent root = loader.load();

            PerfilUsuario controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Perfil de usuario");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
