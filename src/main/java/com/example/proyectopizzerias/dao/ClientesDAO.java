package com.example.proyectopizzerias.dao;

import com.example.proyectopizzerias.util.ConexionBBDD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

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
}
