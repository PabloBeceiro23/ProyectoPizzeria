package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.ClientesDAO;
import com.example.proyectopizzerias.dao.PizzaDAO;
import com.example.proyectopizzerias.model.Pizza;
import com.example.proyectopizzerias.model.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;
import java.util.List;

public class clientesPropietarioController {

    @FXML
    private TableView<Usuario> tablaClientes;
    @FXML
    private TableColumn<Pizza, String> colNombre, colUsuario, colCorreo;

    private final ClientesDAO clientesDAO = new ClientesDAO();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("email"));

        ArrayList<Usuario> clientes = clientesDAO.listarUsuarios();
        ObservableList<Usuario> clientesObservable = FXCollections.observableArrayList(clientes);
        tablaClientes.setItems(clientesObservable);
    }

}
