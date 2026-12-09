package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.ClientesDAO;
import com.example.proyectopizzerias.model.Usuario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyEvent;

import java.util.ArrayList;

public class clientesPropietarioController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Usuario> tablaClientes;
    @FXML private TableColumn<Usuario, String> colNombre;
    @FXML private TableColumn<Usuario, String> colUsuario;
    @FXML private TableColumn<Usuario, String> colEmail;

    private ClientesDAO clientesDAO = new ClientesDAO();

    // Lista completa de clientes (la tabla muestra esta lista o una parte filtrada)
    private ArrayList<Usuario> todosLosClientes = new ArrayList<>();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        todosLosClientes = clientesDAO.listarClientes();
        tablaClientes.setItems(FXCollections.observableArrayList(todosLosClientes));
    }

    // Se ejecuta cada vez que se suelta una tecla en el campo de busqueda, asi mientras vas escribiendo se va actualizando
    @FXML
    private void buscarClientes(KeyEvent event) {
        String texto = txtBuscar.getText().trim().toLowerCase();

        ObservableList<Usuario> filtrados = FXCollections.observableArrayList();

        for (Usuario cliente : todosLosClientes) {
            if (coincide(cliente, texto)) {
                filtrados.add(cliente);
            }
        }

        tablaClientes.setItems(filtrados);
    }

    // si el texto introducido en el textfield coincide con algun nombre de la bbdd devuelve true. Si es true en el for de buscarclientes
    // se añade a la lista que luego es la que se muestra en el tableview
    private boolean coincide(Usuario cliente, String texto) {
        if (texto.isEmpty()) {
            return true;
        }
        if (cliente.getNombre().toLowerCase().contains(texto)) {
            return true;
        }
        if (cliente.getUsuario().toLowerCase().contains(texto)) {
            return true;
        }
        if (cliente.getEmail().toLowerCase().contains(texto)) {
            return true;
        }
        return false;
    }
}