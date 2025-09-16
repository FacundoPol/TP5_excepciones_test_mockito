package ar.edu.unju.fi.modelo;

import ar.edu.unju.fi.excepciones.ValidacionesModelo;

public class ClienteCuentaCorriente extends Cliente{
    private double limitemensual;

    public ClienteCuentaCorriente(int dni, String nombre, String apellido, int telefono, String email, Localidad localidad, double limitemensual) {
        super(dni, nombre, apellido, telefono, email, localidad);
        this.limitemensual = limitemensual;
    }

    public double getLimitemensual() { return limitemensual; }

    @Override
    public void validarCompra(double importe) throws ValidacionesModelo {
        if(importe > limitemensual)
            throw new ValidacionesModelo("El importe excedio el limite mensual");
    }
}
