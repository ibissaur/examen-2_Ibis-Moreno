package co.edu.poli.examen2_Moreno.controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import co.edu.poli.examen2_Moreno.modelo.*;
import co.edu.poli.examen2_Moreno.servicios.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.application.Platform;

public class ControlFormSeguro {

    @FXML private TextField txtSeguroConsulta;
    @FXML private TextArea txtAreaResultado;

    @FXML private TextField txtSeguroCrear;
    @FXML private DatePicker datepk1;
    @FXML private ComboBox<Asegurado> cmbAsegurado;

    @FXML private RadioButton radioVehiculo;
    @FXML private RadioButton radioVida;
    @FXML private ToggleGroup tipo;

    private DAOSeguro daoSeguro;
    private DAOAsegurado daoAsegurado;

    @FXML
    private void initialize() {
        daoSeguro = new DAOSeguro();
        daoAsegurado = new DAOAsegurado();

        datepk1.setValue(LocalDate.now());

        try {
            List<Asegurado> lista = daoAsegurado.readall();
            cmbAsegurado.getItems().setAll(lista);
        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }

        txtSeguroConsulta.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) validarSoloNumeros(txtSeguroConsulta);
        });

        txtSeguroCrear.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal) validarSoloNumeros(txtSeguroCrear);
        });
    }

    @FXML
    private void pressConsulta(ActionEvent event) {

        String numero = txtSeguroConsulta.getText().trim();

        if (numero.isEmpty()) {
            mostrarAlerta("Ingrese número de seguro");
            return;
        }

        try {
            Seguro s = daoSeguro.readone(numero);

            if (s != null)
                txtAreaResultado.setText(s.toString());
            else
                mostrarAlerta("No existe el número de seguro");

        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void pressCreacion(ActionEvent event) {

        String numero = txtSeguroCrear.getText().trim();

        if (numero.isEmpty()) {
            mostrarAlerta("Ingrese el número del seguro.");
            return;
        }

        if (datepk1.getValue() == null) {
            mostrarAlerta("Seleccione la fecha.");
            return;
        }

        String fechaExp = datepk1.getValue()
                .format(DateTimeFormatter.ofPattern("MM/yyyy"));

        Asegurado asegurado = cmbAsegurado.getValue();

        if (asegurado == null) {
            mostrarAlerta("Seleccione un asegurado.");
            return;
        }

        Seguro nuevo;

        if (radioVehiculo.isSelected()) {
            nuevo = new Seguro_de_Vehiculo(numero, fechaExp, true, asegurado, "ABC123");
        } else {
            nuevo = new Seguro_de_Vida(numero, fechaExp, true, asegurado, 1000000);
        }

        try {
            String resultado = daoSeguro.create(nuevo);
            mostrarAlerta(resultado);

            if (resultado.startsWith("✔")) {
                limpiarFormCrear();
            }

        } catch (Exception e) {
            mostrarAlerta(e.getMessage());
        }
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Resultado");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private void limpiarFormCrear() {
        txtSeguroCrear.clear();
        datepk1.setValue(LocalDate.now());
        cmbAsegurado.setValue(null);
        radioVehiculo.setSelected(true);
    }

    private void validarSoloNumeros(TextField txt) {

        String texto = txt.getText().trim();

        if (!texto.isEmpty() && !texto.matches("\\d+")) {
            txt.setStyle("-fx-border-color: red;");
            mostrarAlerta("Solo números son permitidos!");
            txt.clear();
            Platform.runLater(txt::requestFocus);
        } else {
            txt.setStyle("");
        }
    }
}