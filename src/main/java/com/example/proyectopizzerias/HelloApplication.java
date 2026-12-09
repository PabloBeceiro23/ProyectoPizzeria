package com.example.proyectopizzerias;

import com.example.proyectopizzerias.dao.UsuarioDAO;
import com.example.proyectopizzerias.util.Sesion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Sesion.setUsuarioActual(new UsuarioDAO().buscarPorId(1));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/proyectopizzerias/vistas/inicioPropietario.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
