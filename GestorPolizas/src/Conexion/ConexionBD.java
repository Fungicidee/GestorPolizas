package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConexionBD {
    public Connection cnx = null;
    public PreparedStatement ps = null;
    public ResultSet rs = null;

    public Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            cnx = DriverManager.getConnection(
                "jdbc:mysql://127.0.0.1:3306/gestor_polizas?useSSL=false&serverTimezone=UTC", 
                "root", 
                ""
            );
            System.out.println("Conexion exitosa a la base de datos Gestor de Polizas");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontro el driver JDBC de MySQL. " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
        return cnx;
    }

    public void close() {
        try {
            if (cnx != null && !cnx.isClosed()) {
                cnx.close();
                System.out.println("Conexion cerrada correctamente.");
            }
        } catch (SQLException ex) {
            System.out.println("Error al cerrar la conexion: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        ConexionBD objConexion = new ConexionBD();
        objConexion.conectar();
        objConexion.close();
    }
}