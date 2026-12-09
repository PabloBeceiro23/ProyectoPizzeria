package com.example.proyectopizzerias.dao;

import com.example.proyectopizzerias.model.Usuario;
import com.example.proyectopizzerias.util.ConexionBBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public Usuario buscarPorId(int id) {
        String sql = "SELECT id, nombre, usuario, email, password, tipo, activo "
                + "FROM usuarios WHERE id = ?";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("usuario"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("tipo"),
                            rs.getBoolean("activo"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ¿Otro usuario (distinto del mío) ya tiene este nombre de usuario?
    public boolean usuarioEnUso(String usuario, int idPropio) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE usuario = ? AND id <> ?";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setInt(2, idPropio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // ¿Otro usuario (distinto del mío) ya tiene este correo?
    public boolean emailEnUso(String email, int idPropio) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE email = ? AND id <> ?";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, idPropio);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizarPerfil(Usuario u) {
        String sql = "UPDATE usuarios SET nombre = ?, usuario = ?, email = ?, password = ? WHERE id = ?";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPassword());
            ps.setInt(5, u.getId());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}