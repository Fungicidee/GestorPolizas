package modelo;

public class Cliente {
    private int idCliente;
    private int idDespacho;
    private String nombre;
    private String telefono;
    private String direccion;
    private String correo;
    private String ine;

    public Cliente() {}

    public Cliente(int idCliente, int idDespacho, String nombre, String telefono, String direccion, String correo, String ine) {
        this.idCliente = idCliente;
        this.idDespacho = idDespacho;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.correo = correo;
        this.ine = ine;
    }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdDespacho() { return idDespacho; }
    public void setIdDespacho(int idDespacho) { this.idDespacho = idDespacho; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getIne() { return ine; }
    public void setIne(String ine) { this.ine = ine; }

    @Override
    public String toString() {
        return idCliente + " - " + nombre;
    }
}