package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.PizzaDAO;
import com.example.proyectopizzerias.model.Pizza;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class pizzasPropietarioController {

    @FXML
    private TableView<Pizza> tablaPizzas;
    @FXML
    private TableColumn<Pizza, String> colNombre, colPrecio, colDisponibilidad;

    private final PizzaDAO pizzaDAO = new PizzaDAO();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colDisponibilidad.setCellValueFactory(new PropertyValueFactory<>("activa"));

        ArrayList<Pizza> pizzas = pizzaDAO.listarTodas();
        ObservableList<Pizza> pizzasObservable = FXCollections.observableArrayList(pizzas);
        tablaPizzas.setItems(pizzasObservable);
    }
}
