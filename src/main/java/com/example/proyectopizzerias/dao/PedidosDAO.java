package com.example.proyectopizzerias.dao;

import com.example.proyectopizzerias.model.Pedido;
import com.example.proyectopizzerias.util.ConexionBBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PedidosDAO {

    public ArrayList<Pedido> listarTodos() {
        ArrayList<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.id, u.nombre AS cliente, pz.nombre AS pizza, p.fecha, p.estado "
                + "FROM pedidos p "
                + "JOIN usuarios u ON u.id = p.id_usuario "
                + "JOIN pizzas pz ON pz.id = p.id_pizza "
                + "ORDER BY p.fecha DESC";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Pedido(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("pizza"),
                        rs.getTimestamp("fecha").toLocalDateTime(),
                        rs.getString("estado")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizarEstado(int idPedido, String nuevoEstado) {
        String sql = "UPDATE pedidos SET estado = ? WHERE id = ?";
        try (Connection con = new ConexionBBDD().abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoEstado);
            ps.setInt(2, idPedido);

            int filasModificadas = ps.executeUpdate();
            if (filasModificadas > 0) {
                return true;
            } else {
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int contarPedidos() {
        String sql = "SELECT COUNT(*) FROM pedidos";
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

    public int totalIngresos() {
        String sql = "SELECT COALESCE(SUM(importe), 0) FROM pedidos";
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
}
