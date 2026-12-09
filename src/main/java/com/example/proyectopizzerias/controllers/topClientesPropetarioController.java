package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.ClientesDAO;
import com.example.proyectopizzerias.model.TopCliente;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class topClientesPropetarioController {

    @FXML
    private TableView<TopCliente> tablaTop;
    @FXML
    private TableColumn<TopCliente, Integer> colPosicion;
    @FXML
    private TableColumn<TopCliente, String> colCliente;
    @FXML
    private TableColumn<TopCliente, Integer> colPizzas;

    @FXML
    public void initialize() {
        colPosicion.setCellValueFactory(new PropertyValueFactory<>("posicion"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPizzas.setCellValueFactory(new PropertyValueFactory<>("totalPizzas"));

        tablaTop.setItems(FXCollections.observableArrayList(new ClientesDAO().listarTopClientes()));
    }
}