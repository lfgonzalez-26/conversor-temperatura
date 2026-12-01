package controlador;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import modelo.ConversorModel;

public class ConversorController {
    @FXML private TextField centigrados;
    @FXML private TextField fahrenheit;

    @FXML
    private void initialize() {
        centigrados.focusedProperty().addListener((observable, oldValue, focused) -> {
            if (focused) {
                fahrenheit.clear();
            }
        });
        fahrenheit.focusedProperty().addListener((observable, oldValue, focused) -> {
            if (focused) {
                centigrados.clear();
            }
        });
    }

    @FXML
    private void calcular() throws Exception {
        if (fahrenheit.getText().isEmpty()) {
            String texto = centigrados.getText().trim();
            double conversion = ConversorModel.convertir(Double.parseDouble(texto), "F");
            fahrenheit.setText(String.valueOf(conversion));
        } else if (centigrados.getText().isEmpty()) {
            String texto = fahrenheit.getText().trim();
            double conversion = ConversorModel.convertir(Double.parseDouble(texto), "C");
            centigrados.setText(String.valueOf(conversion));
        } else {
            throw new Exception("Error al realizar la conversión.");
        }
    }

    @FXML
    private void salir() {
        Platform.exit();
    }
}
