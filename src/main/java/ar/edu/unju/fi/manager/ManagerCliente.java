package ar.edu.unju.fi.manager;

import ar.edu.unju.fi.excepciones.ValidacionesModelo;
import ar.edu.unju.fi.modelo.Cliente;
import ar.edu.unju.fi.modelo.ClienteCuentaCorriente;
import ar.edu.unju.fi.modelo.ClienteGranCompra;

import java.util.ArrayList;
import java.util.List;

public class ManagerCliente {
    private List<Cliente> clientes;

    public ManagerCliente() {
        this.clientes = new ArrayList<>();
    }

    public void registrarClienteCC(ClienteCuentaCorriente cliente) throws ValidacionesModelo {

        for (Cliente c : clientes) {
            if (c.getDni() == cliente.getDni())
                throw new ValidacionesModelo("El dni ya existe");
            if (cliente.getEmail().equals(c.getEmail()))
                throw new ValidacionesModelo("El email ya existe");
        }

        if(!(cliente.getEmail().contains("@") && cliente.getEmail().contains(".")))
            throw new ValidacionesModelo("El email es incorrecto");

        if(cliente.getLimitemensual() <= 0)
            throw new ValidacionesModelo("El limite es incorrecto");

        this.clientes.add(cliente);
    }

    public void registrarClienteGC(ClienteGranCompra cliente) throws ValidacionesModelo {

        for (Cliente c : clientes) {
            if (c.getDni() == cliente.getDni())
                throw new ValidacionesModelo("El dni ya existe");
            if (cliente.getEmail().equals(c.getEmail()))
                throw new ValidacionesModelo("El email ya existe");
        }

        if(!(cliente.getEmail().contains("@") && cliente.getEmail().contains(".")))
            throw new ValidacionesModelo("El email es incorrecto");

        cliente.validarCompra(cliente.getPorcentajeDescuento());

        this.clientes.add(cliente);
    }

}
