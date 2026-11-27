package com.example.proyectopizzerias.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class inicioPropietarioController {

    @FXML
    private VBox drawer;

    @FXML
    private Button botonMenu;


    public void mostrarDrawer(ActionEvent actionEvent) {
        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);
    }
}
