package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main extends Application {
    public void start (Stage escenario) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Login.fxml"));
        Parent root = loader.load();

        Login controller = loader.getController();
        controller.setStagePrincipal(escenario);

        Scene escena = new Scene(root);
        escenario.setScene(escena);
        escenario.setTitle("Login");
        escenario.show();
    }
    public static void main(String[] args){
    launch(args);
    }

}
