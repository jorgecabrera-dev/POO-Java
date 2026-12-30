package dao;

import db.Conexion;
import static db.Conexion.conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Videojuego;
import model.VideojuegoDigital;
import model.VideojuegoFisico;


public class DaoVideojuego {
    
    public static boolean insertJuegoFisico(int stock, String titulo, String genero, double precioBase, double costoEnvio) {
        String sql = "INSERT INTO videojuego (stock, titulo, genero, precio_base, es_digital, tamano_gb, descuento_digital, costo_envio) VALUES (?, ?, ?, ?, false, NULL, NULL, ?)";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, stock);
            pstmt.setString(2, titulo);
            pstmt.setString(3, genero);
            pstmt.setDouble(4, precioBase);
            pstmt.setDouble(5, costoEnvio);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar videojuego físico: " + e.getMessage());
            return false;
        }
    }

    public static boolean insertJuegoDigital(int stock, String titulo, String genero, double precioBase, double tamanoGB, double descuentoDigital) {
        String sql = "INSERT INTO videojuego (stock, titulo, genero, precio_base, es_digital, tamano_gb, descuento_digital, costo_envio) VALUES (?, ?, ?, ?, true, ?, ?, 0)";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, stock);
            pstmt.setString(2, titulo);
            pstmt.setString(3, genero);
            pstmt.setDouble(4, precioBase);
            pstmt.setDouble(5, tamanoGB);
            pstmt.setDouble(6, descuentoDigital);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar videojuego digital: " + e.getMessage());
            return false;
        }
    }

    public static List<Videojuego> obtenerListaVideojuegos() {
        List<Videojuego> lista = new ArrayList<>();
        String sql = "SELECT * FROM videojuego";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                int id = rs.getInt("id_juego");
                int stock = rs.getInt("stock");
                String titulo = rs.getString("titulo");
                String genero = rs.getString("genero");
                double precioBase = rs.getDouble("precio_base");
                boolean esDigital = rs.getBoolean("es_digital");

                if (esDigital) {
                    double tamanoGB = rs.getDouble("tamano_gb");
                    double descuento = rs.getDouble("descuento_digital");
                    lista.add(new VideojuegoDigital(id, stock, titulo, genero, precioBase, tamanoGB, descuento));
                } else {
                    double costoEnvio = rs.getDouble("costo_envio");
                    lista.add(new VideojuegoFisico(id, stock, titulo, genero, precioBase, costoEnvio));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al listar videojuegos: " + e.getMessage());
        }
        return lista;
    }

    public static boolean eliminarVideojuego(int idJuego) {
        String sqlCheck = "SELECT COUNT(*) FROM venta WHERE id_juego = ?";
        try (Connection con = conectar();
             PreparedStatement pstmtCheck = con.prepareStatement(sqlCheck)) {
            pstmtCheck.setInt(1, idJuego);
            try (ResultSet rs = pstmtCheck.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    System.err.println("No se puede eliminar: El juego tiene " + rs.getInt(1) + " venta(s) asociada(s).");
                    return false;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar ventas del juego: " + e.getMessage());
            return false;
        }

        String sql = "DELETE FROM videojuego WHERE id_juego = ?";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idJuego);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar videojuego: " + e.getMessage());
            return false;
        }
    }

    public static Videojuego buscarPorId(int idJuego) {
        String sql = "SELECT * FROM videojuego WHERE id_juego = ?";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idJuego);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int stock = rs.getInt("stock");
                    String titulo = rs.getString("titulo");
                    String genero = rs.getString("genero");
                    double precioBase = rs.getDouble("precio_base");
                    boolean esDigital = rs.getBoolean("es_digital");

                    if (esDigital) {
                        double tamanoGB = rs.getDouble("tamano_gb");
                        double descuento = rs.getDouble("descuento_digital");
                        return new VideojuegoDigital(idJuego, stock, titulo, genero, precioBase, tamanoGB, descuento);
                    } else {
                        double costoEnvio = rs.getDouble("costo_envio");
                        return new VideojuegoFisico(idJuego, stock, titulo, genero, precioBase, costoEnvio);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar videojuego por ID: " + e.getMessage());
        }
        return null;
    }
    
    public static boolean actualizarVideojuego(int idJuego, String titulo, String genero, double precioBase, int stock) {
        String sql = "UPDATE videojuego SET titulo = ?, genero = ?, precio_base = ?, stock = ? WHERE id_juego = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, titulo);
            pstmt.setString(2, genero);
            pstmt.setDouble(3, precioBase);
            pstmt.setInt(4, stock);
            pstmt.setInt(5, idJuego);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar videojuego en BD: " + e.getMessage());
            return false;
        }
    } 
}
