package ar.edu.unju.fi.modelo;

import ar.edu.unju.fi.excepciones.ValidacionesModelo;

public abstract class Cliente {
    private int dni;
    private String nombre;
    private String apellido;
    private int telefono;
    private String email;
    private Localidad localidad;


    public Cliente(int dni, String nombre, String apellido, int telefono, String email, Localidad localidad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.email = email;
        this.localidad = localidad;
    }

    public Localidad getLocalidad() { return localidad; }

    public int  getDni() { return dni; }
    public String getEmail() { return email; }

    public abstract void validarCompra(double importe) throws ValidacionesModelo;

}
