package com.example.proyectopizzerias.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class inicioPropietarioController {

    @FXML
    private VBox drawer;

    @FXML
    private Button botonMenu;
    @FXML
    private AnchorPane contenedorInterno;


    public void mostrarDrawer(ActionEvent actionEvent) {
        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);
    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            contenedorInterno.getChildren().clear();

            contenedorInterno.getChildren().add(vista);
        } catch (IOException e) {
        }

    }

    public void ventanaPizzas(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/pizzasPropietario.fxml");
    }
}
