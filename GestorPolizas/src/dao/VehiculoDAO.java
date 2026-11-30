package dao;

import conexion.ConexionBD;
import modelo.Vehiculo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAO {

    public boolean registrar(Vehiculo v) {
        String sql = "INSERT INTO Vehiculo (IDcliente, placas, NumSerie, marca, modelo, anio) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, v.getIdCliente());
            ps.setString(2, v.getPlacas());
            ps.setString(3, v.getNumSerie());
            ps.setString(4, v.getMarca());
            ps.setString(5, v.getModelo());
            ps.setInt(6, v.getAnio());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar vehículo: " + e.getMessage());
            return false;
        }
    }

    public List<Vehiculo> listar() {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT * FROM Vehiculo";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Vehiculo v = new Vehiculo(
                    rs.getInt("IDvehiculo"),
                    rs.getInt("IDcliente"),
                    rs.getString("placas"),
                    rs.getString("NumSerie"),
                    rs.getString("marca"),
                    rs.getString("modelo"),
                    rs.getInt("anio")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar vehículos: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Vehiculo v) {
        String sql = "UPDATE Vehiculo SET IDcliente=?, placas=?, NumSerie=?, marca=?, modelo=?, anio=? WHERE IDvehiculo=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, v.getIdCliente());
            ps.setString(2, v.getPlacas());
            ps.setString(3, v.getNumSerie());
            ps.setString(4, v.getMarca());
            ps.setString(5, v.getModelo());
            ps.setInt(6, v.getAnio());
            ps.setInt(7, v.getIdVehiculo());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar vehículo: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int idVehiculo) {
        String sql = "DELETE FROM Vehiculo WHERE IDvehiculo=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idVehiculo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar vehículo: " + e.getMessage());
            return false;
        }
    }
}