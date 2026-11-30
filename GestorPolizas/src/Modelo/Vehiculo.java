package modelo;

public class Vehiculo {
    private int idVehiculo;
    private int idCliente;
    private String placas;
    private String numSerie;
    private String marca;
    private String modelo;
    private int anio;

    public Vehiculo() {}

    public Vehiculo(int idVehiculo, int idCliente, String placas, String numSerie, String marca, String modelo, int anio) {
        this.idVehiculo = idVehiculo;
        this.idCliente = idCliente;
        this.placas = placas;
        this.numSerie = numSerie;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }

    public String getNumSerie() { return numSerie; }
    public void setNumSerie(String numSerie) { this.numSerie = numSerie; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    @Override
    public String toString() {
        return placas + " (" + marca + " " + modelo + ")";
    }
}