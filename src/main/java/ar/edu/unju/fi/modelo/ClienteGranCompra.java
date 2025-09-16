package ar.edu.unju.fi.modelo;

import ar.edu.unju.fi.excepciones.ValidacionesModelo;

public class ClienteGranCompra extends Cliente{

    private double porcentajeDescuento;

    public ClienteGranCompra(int dni, String nombre, String apellido, int telefono, String email, Localidad localidad,double porcentajeDescuento) {
        super(dni, nombre, apellido, telefono, email, localidad);
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    @Override
    public void validarCompra(double porcentajeDescuento) throws ValidacionesModelo {
        if(porcentajeDescuento < 0 || porcentajeDescuento > 1)
            throw new ValidacionesModelo("Porcentaje de descuento no valido");
    }
}
