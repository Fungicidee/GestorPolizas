package modelo;

public class PolizaCobertura {
    private int idPolizaCobertura;
    private int idPoliza;
    private int idCobertura;
    private int cantidad;

    public PolizaCobertura() {}

    public PolizaCobertura(int idPoliza, int idCobertura, int cantidad) {
        this.idPoliza = idPoliza;
        this.idCobertura = idCobertura;
        this.cantidad = cantidad;
    }

    public int getIdPolizaCobertura() { return idPolizaCobertura; }
    public void setIdPolizaCobertura(int idPolizaCobertura) { this.idPolizaCobertura = idPolizaCobertura; }

    public int getIdPoliza() { return idPoliza; }
    public void setIdPoliza(int idPoliza) { this.idPoliza = idPoliza; }

    public int getIdCobertura() { return idCobertura; }
    public void setIdCobertura(int idCobertura) { this.idCobertura = idCobertura; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}