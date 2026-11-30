package Conexion;

public class PruebaConexion {
    public static void main(String[] args) {
        ConexionBD objConexion = new ConexionBD();
        
        objConexion.conectar();
        
        if (objConexion.cnx != null) {
            System.out.println("Conexion exitosa a la base de datos");
        } else {
            System.out.println("La conexion fallo.");
        }
        
        objConexion.close();
    }
}