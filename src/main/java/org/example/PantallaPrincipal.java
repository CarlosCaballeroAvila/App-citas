package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class PantallaPrincipal {
    private Stage stagePrincipal;
    public void setStagePrincipal(Stage stage) {
        this.stagePrincipal = stage;
    }

    @FXML
    private Button BotonAjustes;

    @FXML
    private Button BotonChatsPP;

    @FXML
    private Button BotonContactarPantallaPrincipal;

    @FXML
    private Button BotonPerfilUsuarioPP;

    @FXML
    void AbrirVentanaChats(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Mensajes.fxml"));
            Parent root = loader.load();

            Mensajes controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Chats");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void AbrirVentanaElegirMetodoDeContacto(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/formulario de contacto.fxml"));
            Parent root = loader.load();

            FormularioDeContacto controller = loader.getController();
            controller.setStagePrincipal(stagePrincipal);

            Scene scene = new Scene(root);
            stagePrincipal.setScene(scene);
            stagePrincipal.setTitle("Formulario de contacto");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void AbrirVentanaFiltro(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/filtro.fxml"));
            Parent root = loader.load();

            Stage ventanafiltro = new Stage();
            ventanafiltro.setTitle("filtro");
            ventanafiltro.setScene(new Scene(root));
            ventanafiltro.showAndWait();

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

}
