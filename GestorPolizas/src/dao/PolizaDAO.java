package dao;

import conexion.ConexionBD;
import modelo.Poliza;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PolizaDAO {

    // Registra la póliza y devuelve su ID generado para asociar coberturas
    public int registrar(Poliza p) {
        String sql = "INSERT INTO Poliza (IDagente, IDcliente, IDvehiculo, IDaseguradora, NumeroPoliza, fechaInicio, fechaVencimiento, costoTotal, Estado) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdAgente());
            ps.setInt(2, p.getIdCliente());
            ps.setInt(3, p.getIdVehiculo());
            ps.setInt(4, p.getIdAseguradora());
            ps.setString(5, p.getNumeroPoliza());
            ps.setDate(6, p.getFechaInicio());
            ps.setDate(7, p.getFechaVencimiento());
            ps.setDouble(8, p.getCostoTotal());
            ps.setString(9, p.getEstado());

            if (ps.executeUpdate() > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al registrar póliza: " + e.getMessage());
        }
        return -1;
    }

    // Asocia una cobertura y su cantidad en la tabla intermedia Poliza_Cobertura
    public boolean agregarCoberturaAPoliza(int idPoliza, int idCobertura, int cantidad) {
        String sql = "INSERT INTO Poliza_Cobertura (IDpoliza, IDcobertura, cantidad) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idPoliza);
            ps.setInt(2, idCobertura);
            ps.setInt(3, cantidad);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al asignar cobertura a la póliza: " + e.getMessage());
            return false;
        }
    }

    public List<Poliza> listar() {
        List<Poliza> lista = new ArrayList<>();
        String sql = "SELECT * FROM Poliza";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Poliza p = new Poliza(
                    rs.getInt("IDpoliza"),
                    rs.getInt("IDagente"),
                    rs.getInt("IDcliente"),
                    rs.getInt("IDvehiculo"),
                    rs.getInt("IDaseguradora"),
                    rs.getString("NumeroPoliza"),
                    rs.getDate("fechaInicio"),
                    rs.getDate("fechaVencimiento"),
                    rs.getDouble("costoTotal"),
                    rs.getString("Estado")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar pólizas: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Poliza p) {
        String sql = "UPDATE Poliza SET IDagente=?, IDcliente=?, IDvehiculo=?, IDaseguradora=?, NumeroPoliza=?, "
                   + "fechaInicio=?, fechaVencimiento=?, costoTotal=?, Estado=? WHERE IDpoliza=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdAgente());
            ps.setInt(2, p.getIdCliente());
            ps.setInt(3, p.getIdVehiculo());
            ps.setInt(4, p.getIdAseguradora());
            ps.setString(5, p.getNumeroPoliza());
            ps.setDate(6, p.getFechaInicio());
            ps.setDate(7, p.getFechaVencimiento());
            ps.setDouble(8, p.getCostoTotal());
            ps.setString(9, p.getEstado());
            ps.setInt(10, p.getIdPoliza());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar póliza: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idPoliza) {
        String sql = "DELETE FROM Poliza WHERE IDpoliza=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idPoliza);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar póliza: " + e.getMessage());
            return false;
        }
    }
}