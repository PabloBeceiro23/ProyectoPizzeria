package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.PizzaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class inicioContenidoController {

    @FXML
    private Label labelPizzas;

    @FXML
    public void initialize(){
        labelPizzas.setText(String.valueOf(new PizzaDAO().contarActivas()));
    }

}
