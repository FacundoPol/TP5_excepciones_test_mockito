package ar.edu.unju.fi.modelo;

public class ServicioEmail {

    public void enviarEmail(Compra compra) {
        System.out.println("Enviando email a: "+compra.getCliente().getEmail() + " Importe de la compra: "+compra.getImporte());
    }
}
