package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class InteresadosEnTi {
    private Stage stagePrincipal;
    public void setStagePrincipal(Stage stage) {
        this.stagePrincipal = stage;
    }


    @FXML
    private Button BotonVerSolicitud;

    @FXML
    void AbrirVentanaTeQuiereConocer(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/TeQuiereConocerFormulario.fxml"));
            Parent root = loader.load();

            Stage ventanaTeQuiere = new Stage();
            ventanaTeQuiere.setTitle("Te quiere conocer formulario");
            ventanaTeQuiere.setScene(new Scene(root));
            ventanaTeQuiere.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
