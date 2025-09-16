package ar.edu.unju.fi.manager;

import ar.edu.unju.fi.excepciones.ValidacionesModelo;
import ar.edu.unju.fi.modelo.Cliente;
import ar.edu.unju.fi.modelo.Compra;
import ar.edu.unju.fi.modelo.Localidad;
import ar.edu.unju.fi.modelo.ServicioEmail;

import java.util.ArrayList;
import java.util.List;


public class ManagerCompra {
    private List<Compra> compras;
    private ServicioEmail email = new ServicioEmail();

    public void setEmail(ServicioEmail email) {
        this.email = email;
    }

    public ManagerCompra() {
        compras = new ArrayList<>();
    }

    public void registrarCompra(Compra compra) throws ValidacionesModelo {
        if(compra.getImporte() <= 0 )
            throw new ValidacionesModelo("Importe debe ser mayor que 0");

        compra.getCliente().validarCompra(compra.getImporte());

        this.compras.add(compra);
        email.enviarEmail(compra);
    }

    public int obtenerCompras(Cliente cliente){
        int cantidad = 0;
        for (Compra compra : compras){
            if(compra.getCliente().equals(cliente)){
                cantidad++;
            }
        }
        return cantidad;
    }

    public double mostrarImporteTotalLocalidad(Localidad localidad){
        double importe = 0;
        for (Compra compra : compras){
            if(compra.getCliente().getLocalidad().equals(localidad)){
                importe = importe + compra.getImporte();
            }
        }

        return importe;
    }



}
