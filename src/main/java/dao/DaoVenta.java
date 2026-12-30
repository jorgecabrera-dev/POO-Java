package dao;

import static db.Conexion.conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;
import model.Venta;
import model.Videojuego;
import model.VideojuegoDigital;


public class DaoVenta {
    
    public static boolean registrarVenta(int idCliente, int idJuego, double total) {
        Connection con = null;
        try {
            con = conectar();
            con.setAutoCommit(false);


            String sqlVenta = "INSERT INTO venta (id_cliente, id_juego, total_pagado) VALUES (?, ?, ?)";
            try (PreparedStatement pstmtV = con.prepareStatement(sqlVenta)) {
                pstmtV.setInt(1, idCliente);
                pstmtV.setInt(2, idJuego);
                pstmtV.setDouble(3, total);
                pstmtV.executeUpdate();
            }


            String sqlStock = "UPDATE videojuego SET stock = stock - 1 WHERE id_juego = ? AND stock > 0";
            try (PreparedStatement pstmtS = con.prepareStatement(sqlStock)) {
                pstmtS.setInt(1, idJuego);
                int filasAfectadas = pstmtS.executeUpdate();
                if (filasAfectadas == 0) {
                    con.rollback(); 
                    return false;
                }
            }

            con.commit(); 
            return true;

        } catch (SQLException e) {
            System.err.println("Error en transacción de venta: " + e.getMessage());
            if (con != null) {
                try { 
                    con.rollback(); 
                } catch (SQLException ex) { 
                    System.err.println("Error en rollback: " + ex.getMessage()); 
                }
            }
            return false;
        } finally {
            if (con != null) {
                try { 
                    con.close(); 
                } catch (SQLException ex) { 
                    System.err.println("Error al cerrar conexion: " + ex.getMessage()); 
                }
            }
        }
    }

    public static List<Venta> obtenerListaVentas() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT v.id_venta, v.total_pagado, v.created_at AS fecha, "
                   + "c.id_cliente, c.nombre AS cliente_nombre, c.rut AS cliente_rut, "
                   + "j.id_juego, j.titulo AS juego_titulo, j.genero, j.precio_base, j.stock "
                   + "FROM venta v "
                   + "JOIN cliente c ON v.id_cliente = c.id_cliente "
                   + "JOIN videojuego j ON v.id_juego = j.id_juego "
                   + "ORDER BY v.id_venta ASC";

        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) 
        {

            while (rs.next()) {
                int idV = rs.getInt("id_venta");
                double total = rs.getDouble("total_pagado");
                String fecha = rs.getString("fecha");

                Cliente c = new Cliente(rs.getInt("id_cliente"), rs.getString("cliente_nombre"), rs.getString("cliente_rut"));
                
                Videojuego j = new VideojuegoDigital(
                    rs.getInt("id_juego"),
                    rs.getInt("stock"),
                    rs.getString("juego_titulo"),
                    rs.getString("genero"),
                    rs.getDouble("precio_base"),
                    0, 0
                );

                lista.add(new Venta(idV, c, j, total, fecha));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener ventas: " + e.getMessage());
        }
        return lista;
    }
}
