package controlador;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import vista.Conversor;

import java.awt.event.ActionEvent;
import java.net.URL;

public class HomeController {
    @FXML
    public void irAConversor(javafx.event.ActionEvent event) {
        URL resource = Conversor.class.getResource("/vista/Conversor.fxml");

        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene escenaConversor = new Scene(loader.load());

            stage.setScene(escenaConversor);
            stage.show();
        } catch (Exception e) {
            throw new RuntimeException("No pudo cargar la aplicación.", e);
        }
    }
}
