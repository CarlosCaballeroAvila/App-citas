package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class Login {
    private Stage stagePrincipal;

    @FXML
    private Button BotonCrearCuenta;

    @FXML
    private Button BotonCreditos;

    @FXML
    private Button BotonInicioSesion;

    public void setStagePrincipal(Stage stage){
        this.stagePrincipal = stage;
    }

    @FXML
    void AbrirVentanaCrearCuenta(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Registrarse.fxml"));
            Parent root = loader.load();

            Registrarse controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Registrarse");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void AbrirVentanaCreditos(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Creditos.fxml"));
            Parent root = loader.load();

            Stage ventanaCreditos = new Stage();
            ventanaCreditos.setTitle("Creditos");
            ventanaCreditos.setScene(new Scene(root));
            ventanaCreditos.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void AbrirVentanaIniciarSesion(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/IniciarSesion.fxml"));
            Parent root = loader.load();

            IniciarSesion controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Iniciar Sesion");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
