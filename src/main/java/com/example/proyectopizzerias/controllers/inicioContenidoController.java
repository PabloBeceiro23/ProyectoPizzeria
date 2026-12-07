package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.ClientesDAO;
import com.example.proyectopizzerias.dao.PedidosDAO;
import com.example.proyectopizzerias.dao.PizzaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class inicioContenidoController {

    @FXML
    private Label labelPizzas,labelClientes,labelPedidos,labelDinero;

    @FXML
    public void initialize(){
        labelPizzas.setText(String.valueOf(new PizzaDAO().contarActivas()));
        labelClientes.setText(String.valueOf(new ClientesDAO().contarClientesActivos()));
        labelPedidos.setText(String.valueOf(new PedidosDAO().contarPedidos()));
        labelDinero.setText(String.valueOf(new PedidosDAO().totalIngresos()));

    }

}
