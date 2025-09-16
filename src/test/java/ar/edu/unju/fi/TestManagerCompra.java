package ar.edu.unju.fi;

import ar.edu.unju.fi.manager.ManagerCliente;
import ar.edu.unju.fi.manager.ManagerCompra;
import ar.edu.unju.fi.modelo.*;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;

@DisplayName("Test Manager Compra")
class TestManagerCompra {
   static  ManagerCompra manager;
   static ClienteCuentaCorriente cliente;
   static ClienteGranCompra cliente2;
   static Localidad localidad;
   static Compra compra;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        System.out.println("Iniciando Test...");
    }

    @AfterAll
    static void tearDownAfterClass() throws Exception {
        System.out.println("Limpiando variables...");
        manager = null;
        localidad = null;
        cliente = null;
        cliente2 = null;
        compra = null;
        System.out.println("finalizando...");
    }

    @BeforeEach
    void setUp() throws Exception {
        System.out.println("Configurando en SetUp...");
        manager = new ManagerCompra();
        localidad =  new Localidad(1,"Jujuy","AA4600");
        cliente = new ClienteCuentaCorriente(11111111,"Marcos","Perez",5555555,"mperez@gmail.com",localidad,400);
        cliente2 = new ClienteGranCompra(22222222,"Juan","Bautista",6666666,"jbautista@gmail.com",localidad,0.20);
        compra = new Compra(1, LocalDate.now(),350,cliente);
    }

    @AfterEach
    void tearDown() throws Exception {
        System.out.println("Pasando al siguiente test ----->");
    }

    @DisplayName("Test Registrar Compra")
    @Test
    void testRegistrarCompra() {
        System.out.println("Registrando Compra...");
        assertDoesNotThrow(() -> manager.registrarCompra(compra));
        System.out.println("Compra registrada con exito...");
    }

    @DisplayName("Test Cantidad Compras Cliente")
    @Test
    void testCantidadComprasCliente() {
        assertDoesNotThrow(() -> manager.registrarCompra(compra));
        assertDoesNotThrow(() -> manager.registrarCompra(compra));
        System.out.println("Calculando cantidad Compras Cliente...");
        assertEquals(2,manager.obtenerCompras(cliente));
        System.out.println("Calculo realizado con exito");
    }

    @DisplayName("Test Importe Total Localiad")
    @Test
    void testImporteTotalLocalidad() {
        assertDoesNotThrow(() -> manager.registrarCompra(compra));
        assertDoesNotThrow(() -> manager.registrarCompra(compra));
        System.out.println("Calculando importe total Localidad...");
        assertEquals(700,manager.mostrarImporteTotalLocalidad(localidad));
        System.out.println("Calculo realizado con exito");
    }

    @DisplayName("Envio Email")
    @Test
    void testEnvioEmail() {

        ServicioEmail email = Mockito.mock(ServicioEmail.class);
        manager.setEmail(email);
        assertDoesNotThrow(() -> manager.registrarCompra(compra));
        verify(email,times(1)).enviarEmail(compra);
    }
}
