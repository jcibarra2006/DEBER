package com.proyects.deber;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

public class Futuro_Tech_Control {

    @FXML
    private Button Bntregistro;

    @FXML
    private ComboBox<String> Cmbregistro;

    private ObservableList<String> opciones = FXCollections.observableArrayList(
            "Entrada", "Salida");

    @FXML
    public void initialize() {
        Cmbregistro.setItems(opciones);
    }

    @FXML
    private TableColumn<?, ?> Tbcnombre;

    @FXML
    private TableColumn<?, ?> Tbcregistro;

    @FXML
    private TextField TxtNombre;

    @FXML
    private Button bntsalir;

    @FXML
    private TableColumn<?, ?> tbcmarcacion;

}
