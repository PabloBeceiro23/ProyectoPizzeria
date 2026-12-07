package com.example.proyectopizzerias.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class inicioPropietarioController {

    @FXML
    private VBox drawer;

    @FXML
    private Button botonMenu;
    @FXML
    private AnchorPane contenedorInterno;
    @FXML
    private Button cerrarSesionBoton;

    // se carga el anchor pane interno con los datos de las consultas sql del menu principal
    @FXML
    public void initialize() {
        cargarVista("/com/example/proyectopizzerias/vistas/contenidoInicioPropietario.fxml");
    }


    public void mostrarDrawer(ActionEvent actionEvent) {
        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);
    }

    private void cargarVista(String ruta) {

        try {
            Parent vista = FXMLLoader.load(getClass().getResource(ruta));

            contenedorInterno.getChildren().setAll(vista);
            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void ventanaPizzas(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/pizzasPropietario.fxml");
    }

    public void ventanaInicio(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/contenidoInicioPropietario.fxml");
    }

    public void ventanaClientes(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/clientesPropietario.fxml");
    }

    public void ventanaTopClientes(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/topClientesPropietario.fxml");
    }

    public void ventanaPedidos(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/pedidosPropietario.fxml");
    }

    public void ventanaPerfil(ActionEvent actionEvent) {
        cargarVista("/com/example/proyectopizzerias/vistas/perfilPropietario.fxml");
    }

    public void cerrarSesion(ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/proyectopizzerias/vistas/loginVista.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) cerrarSesionBoton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();

    }
}
