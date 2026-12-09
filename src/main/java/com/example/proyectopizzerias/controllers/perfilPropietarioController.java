package com.example.proyectopizzerias.controllers;

import com.example.proyectopizzerias.dao.UsuarioDAO;
import com.example.proyectopizzerias.model.Usuario;
import com.example.proyectopizzerias.util.Sesion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class perfilPropietarioController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtUsuario;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    public void initialize() {
        Usuario actual = Sesion.getUsuarioActual();

        if (actual == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "No hay ningún usuario con la sesión iniciada.");
            return;
        }

        // Mostrar los datos actuales del propietario
        txtNombre.setText(actual.getNombre());
        txtUsuario.setText(actual.getUsuario());
        txtEmail.setText(actual.getEmail());
        txtPassword.setText(actual.getPassword());
    }

    @FXML
    private void guardarCambios(ActionEvent event) {
        Usuario actual = Sesion.getUsuarioActual();

        if (actual == null) {
            mostrarAlerta(Alert.AlertType.ERROR, "No hay ningún usuario con la sesión iniciada.");
            return;
        }

        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String email = txtEmail.getText().trim();
        String password = txtPassword.getText();

        // 1. Comprobar que no hay campos vacíos
        if (nombre.isEmpty() || usuario.isEmpty() || email.isEmpty() || password.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Rellena todos los campos.");
            return;
        }

        // 2. Comprobar que el correo parece un correo
        if (!email.contains("@")) {
            mostrarAlerta(Alert.AlertType.WARNING, "El correo electrónico no es válido.");
            return;
        }

        // 3. Comprobar que nadie más usa ese usuario o ese correo
        if (usuarioDAO.usuarioEnUso(usuario, actual.getId())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Ese nombre de usuario ya está en uso.");
            return;
        }
        if (usuarioDAO.emailEnUso(email, actual.getId())) {
            mostrarAlerta(Alert.AlertType.WARNING, "Ese correo electrónico ya está en uso.");
            return;
        }

        // 4. Guardar en la base de datos
        Usuario modificado = new Usuario(actual.getId(), nombre, usuario, email,
                password, actual.getTipo(), actual.isActivo());

        boolean guardado = usuarioDAO.actualizarPerfil(modificado);

        if (guardado) {
            Sesion.setUsuarioActual(modificado);   // la sesión también se actualiza
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cambios guardados correctamente.");
        } else {
            mostrarAlerta(Alert.AlertType.ERROR, "No se pudieron guardar los cambios.");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String mensaje) {
        Alert alerta = new Alert(tipo, mensaje);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }
}