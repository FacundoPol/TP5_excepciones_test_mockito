package ar.edu.unju.fi;

import ar.edu.unju.fi.excepciones.ValidacionesModelo;
import ar.edu.unju.fi.manager.ManagerCliente;
import ar.edu.unju.fi.modelo.Cliente;
import ar.edu.unju.fi.modelo.ClienteCuentaCorriente;
import ar.edu.unju.fi.modelo.ClienteGranCompra;
import ar.edu.unju.fi.modelo.Localidad;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test ManagerCliente")
class TestManagerCliente {

    static ManagerCliente manager;
    static ClienteCuentaCorriente cliente;
    static ClienteGranCompra cliente2;
    static Localidad localidad;
    static Localidad localidad2;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        System.out.println("Iniciando Test...");
    }

    @AfterAll
    static void tearDownAfterClass() throws Exception {
        System.out.println("finalizando...");
    }

    @BeforeEach
    void setUp() throws Exception {
        System.out.println("Configurando en SetUp...");
        manager = new ManagerCliente();
        localidad =  new Localidad(1,"Jujuy","AA4600");
        localidad2 =  new Localidad(1,"Salta","AA4500");
        cliente = new ClienteCuentaCorriente(11111111,"Marcos","Perez",5555555,"mperez@gmail.com",localidad,400);
        cliente2 = new ClienteGranCompra(22222222,"Juan","Bautista",6666666,"jbautista@gmail.com",localidad2,0.20);
    }

    @AfterEach
    void tearDown() throws Exception {
        System.out.println("Limpiando variables...");
        manager = null;
        cliente = null;
        cliente2 = null;
        localidad = null;
        localidad2 = null;
    }

    @DisplayName("Test Registrar Cliente Cuenta Corriente")
    @Test
    void testRegistrarClienteCuentaCorriente()
    {
        System.out.println("Registrando Cliente...");
        assertDoesNotThrow(() -> manager.registrarClienteCC(cliente));
        System.out.println("Cliente registrado exitosamente...");
    }

    @DisplayName("Test Registrar Cliente Gran Compra")
    @Test
    void testRegistrarClienteGranCompra()
    {
        System.out.println("Registrando Cliente...");
        assertDoesNotThrow(() -> manager.registrarClienteGC(cliente2));
        System.out.println("Cliente registrado exitosamente...");
    }



}
