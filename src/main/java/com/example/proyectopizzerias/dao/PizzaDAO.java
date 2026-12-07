package com.example.proyectopizzerias.dao;

import com.example.proyectopizzerias.model.Pizza;
import com.example.proyectopizzerias.util.ConexionBBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PizzaDAO {
    public int contarActivas() {
        String sql = "SELECT COUNT(*) FROM pizzas WHERE activa = TRUE";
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

    //se listan todas las pizzas y se devuelven en un arraylist
    public ArrayList<Pizza> listarTodas() {
        ArrayList<Pizza> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion, precio, imagen, activa FROM pizzas ORDER BY id";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // en cada iteracion se crea una pizza con los campos de la consulta y se añade a la lista que se va a devolver
            while (rs.next()) {
                lista.add(new Pizza(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio"),
                        rs.getString("imagen"),
                        rs.getBoolean("activa")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean insertar(Pizza p) {
        String sql = "INSERT INTO pizzas (nombre, descripcion, precio, imagen, activa) VALUES (?, ?, ?, ?, TRUE)";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getImagen());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(Pizza p) {
        String sql = "UPDATE pizzas SET nombre = ?, descripcion = ?, precio = ?, imagen = ? WHERE id = ?";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getImagen());
            ps.setInt(5, p.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
