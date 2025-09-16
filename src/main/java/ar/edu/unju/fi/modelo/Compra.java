package ar.edu.unju.fi.modelo;

import java.time.LocalDate;

public class Compra {
    private int id;
    private LocalDate fecha;
    private double importe;
    private Cliente cliente;

    public Cliente getCliente() { return cliente; }

    public double getImporte() { return importe; }

    public Compra(int id, LocalDate fecha, double importe, Cliente cliente) {
        this.id = id;
        this.fecha = fecha;
        this.importe = importe;
        this.cliente = cliente;
    }
}
