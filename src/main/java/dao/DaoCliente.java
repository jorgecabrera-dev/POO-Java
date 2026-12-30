package dao;

import db.Conexion;
import static db.Conexion.conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;


public class DaoCliente {
    
    public static boolean insertCliente(String nombre, String rut) {
        String sql = "INSERT INTO cliente (nombre, rut) VALUES (?, ?)";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, nombre);
            pstmt.setString(2, rut);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar cliente: " + e.getMessage());
            return false;
        }
    }

    public static Cliente buscarPorId(int idBuscado) {
        String sql = "SELECT id_cliente, nombre, rut FROM cliente WHERE id_cliente = ?";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idBuscado);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(rs.getInt("id_cliente"), rs.getString("nombre"), rs.getString("rut"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar cliente por ID: " + e.getMessage());
        }
        return null;
    }

    public static boolean borraPorId(int idBuscado) {
        String sqlCheck = "SELECT COUNT(*) FROM venta WHERE id_cliente = ?";
        try (Connection con = conectar();
             PreparedStatement pstmtCheck = con.prepareStatement(sqlCheck)) {
            pstmtCheck.setInt(1, idBuscado);
            try (ResultSet rs = pstmtCheck.executeQuery()) {
                if (rs.next() && rs.getInt(1) > 0) {
                    System.err.println("No se puede eliminar: El cliente tiene " + rs.getInt(1) + " venta(s) asociada(s).");
                    return false;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar ventas del cliente: " + e.getMessage());
            return false;
        }

        String sql = "DELETE FROM cliente WHERE id_cliente = ?";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setInt(1, idBuscado);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }

    public static List<Cliente> obtenerListaClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, nombre, rut FROM cliente";
        try (Connection con = conectar();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cliente(rs.getInt("id_cliente"), rs.getString("nombre"), rs.getString("rut")));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener lista de clientes: " + e.getMessage());
        }
        return lista;
    }
    
    public static boolean actualizarCliente(int idCliente, String nombre, String rut) {
        String sql = "UPDATE cliente SET nombre = ?, rut = ? WHERE id_cliente = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            pstmt.setString(2, rut);
            pstmt.setInt(3, idCliente);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente en BD: " + e.getMessage());
            return false;
        }
    }
}
