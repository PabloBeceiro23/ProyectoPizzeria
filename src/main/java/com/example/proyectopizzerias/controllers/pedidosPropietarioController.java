package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.PedidosDAO;
import com.example.proyectopizzerias.model.Pedido;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Arrays;
import java.util.List;

public class pedidosPropietarioController {

    private static final List<String> ESTADOS = Arrays.asList("Pendiente", "En proceso", "A recoger");

    @FXML private TableView<Pedido> tablaPedidos;
    @FXML private TableColumn<Pedido, String> colCliente, colFecha, colPizza, colEstado;

    private final PedidosDAO pedidosDAO = new PedidosDAO();

    @FXML
    public void initialize() {
        colCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaTexto"));
        colPizza.setCellValueFactory(new PropertyValueFactory<>("pizza"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        // Cada celda de la columna Estado muestra un ComboBox
        colEstado.setCellFactory(col -> new TableCell<Pedido, String>() {

            private final ComboBox<String> combo =
                    new ComboBox<>(FXCollections.observableArrayList(ESTADOS));

            {   // se ejecuta una vez, al crear la celda
                combo.setOnAction(e -> {

                    // Buscar el pedido de esta fila
                    Pedido pedido = null;
                    if (getTableRow() != null) {
                        pedido = getTableRow().getItem();
                    }

                    String nuevo = combo.getValue();

                    // Sin pedido o sin cambio real: no se hace nada
                    if (pedido == null || nuevo == null || nuevo.equals(pedido.getEstado())) {
                        return;
                    }

                    if (pedidosDAO.actualizarEstado(pedido.getId(), nuevo)) {
                        pedido.setEstado(nuevo);
                    } else {
                        combo.setValue(pedido.getEstado());   // se deshace el cambio
                        mostrarAlerta(Alert.AlertType.ERROR,
                                "No se pudo actualizar el estado del pedido.");
                    }
                });
            }

            @Override
            protected void updateItem(String estado, boolean vacio) {
                super.updateItem(estado, vacio);
                if (vacio || getTableRow() == null || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    combo.setValue(getTableRow().getItem().getEstado());
                    setGraphic(combo);
                }
            }
        });

        cargarPedidos();
    }

    private void cargarPedidos() {
        tablaPedidos.setItems(FXCollections.observableArrayList(pedidosDAO.listarTodos()));
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}