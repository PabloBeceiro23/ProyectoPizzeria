package com.example.proyectopizzerias.dao;

import com.example.proyectopizzerias.model.TopCliente;
import com.example.proyectopizzerias.model.Usuario;
import com.example.proyectopizzerias.util.ConexionBBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientesDAO {
    public int contarClientesActivos() {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            } else {
                return 0;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public ArrayList<Usuario> listarClientes() {
        ArrayList<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, usuario, email, tipo, activo "
                + "FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE "
                + "ORDER BY nombre";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // La contraseña no se carga porque no se muestra en la tabla
                lista.add(new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("email"),
                        "",
                        rs.getString("tipo"),
                        rs.getBoolean("activo")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public ArrayList<Usuario> listarUsuarios() {
        String sql = "SELECT id, nombre, usuario, email, password, tipo, activo FROM usuarios ORDER BY id ASC";
        ArrayList<Usuario> lista = new ArrayList<>();

        try (Connection conn = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("nombre"));
                u.setUsuario(rs.getString("usuario"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                u.setTipo(rs.getString("tipo"));
                u.setActivo(rs.getBoolean("activo"));

                lista.add(u);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los usuarios", e);
        }

        return lista;
    }

    public ArrayList<TopCliente> listarTopClientes() {
        ArrayList<TopCliente> lista = new ArrayList<>();
        String sql = "SELECT u.nombre, SUM(p.cantidad) AS total_pizzas "
                + "FROM pedidos p "
                + "JOIN usuarios u ON u.id = p.id_usuario "
                + "GROUP BY u.id, u.nombre "
                + "ORDER BY total_pizzas DESC, u.nombre "
                + "LIMIT 5";

        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int posicion = 1;
            // se recorre el resultado de la query sql y se va creando el arraylist con objetos TopCliente para luego poder mostrarlo
            // en la tabla de la vista
             while (rs.next()) {
                lista.add(new TopCliente(posicion++, rs.getString("nombre"),rs.getInt("total_pizzas")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
