package vista;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.event.ActionEvent;
import java.net.URL;

public class Home extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        URL resource = Home.class.getResource("/vista/Home.fxml");

        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Scene escena = new Scene(loader.load());

            stage.setTitle("Conversor de Temperatura");
            stage.setScene(escena);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("No se pudo lanzar la aplicación.", e);
        }
    }
}
