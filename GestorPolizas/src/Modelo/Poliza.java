package modelo;

import java.sql.Date;

public class Poliza {
    private int idPoliza;
    private int idAgente;
    private int idCliente;
    private int idVehiculo;
    private int idAseguradora;
    private String numeroPoliza;
    private Date fechaInicio;
    private Date fechaVencimiento;
    private double costoTotal;
    private String estado;

    public Poliza() {}

    public Poliza(int idPoliza, int idAgente, int idCliente, int idVehiculo, int idAseguradora,
                  String numeroPoliza, Date fechaInicio, Date fechaVencimiento, double costoTotal, String estado) {
        this.idPoliza = idPoliza;
        this.idAgente = idAgente;
        this.idCliente = idCliente;
        this.idVehiculo = idVehiculo;
        this.idAseguradora = idAseguradora;
        this.numeroPoliza = numeroPoliza;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.costoTotal = costoTotal;
        this.estado = estado;
    }

    public int getIdPoliza() { return idPoliza; }
    public void setIdPoliza(int idPoliza) { this.idPoliza = idPoliza; }

    public int getIdAgente() { return idAgente; }
    public void setIdAgente(int idAgente) { this.idAgente = idAgente; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public int getIdAseguradora() { return idAseguradora; }
    public void setIdAseguradora(int idAseguradora) { this.idAseguradora = idAseguradora; }

    public String getNumeroPoliza() { return numeroPoliza; }
    public void setNumeroPoliza(String numeroPoliza) { this.numeroPoliza = numeroPoliza; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Date fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public double getCostoTotal() { return costoTotal; }
    public void setCostoTotal(double costoTotal) { this.costoTotal = costoTotal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}