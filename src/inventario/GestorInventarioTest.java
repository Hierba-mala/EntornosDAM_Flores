package inventario;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;

public class GestorInventarioTest {
    private GestorInventario gestor;
    private Producto smartphone;

    @Before
    public void setUp() {
        gestor = new GestorInventario();
        // ID: P01, Nombre: S24, Stock: 10, Mínimo: 3, Coste: 800.00€
        smartphone = new Producto("P01", "S24 Ultra", 10, 3, 800.0);
    }

    // --- PRUEBAS DE RENTABILIDAD Y FINANZAS ---
    
    @Test
    public void testCalcularPrecioVentaCorrecto() {
        // Un margen del 25% sobre 800€ debe resultar en 1000€
        double resultado = gestor.calcularPrecioVenta(smartphone, 0.25);
        assertEquals(1000.0, resultado, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMargenNegativoLanzaExcepcion() {
        // No se permiten márgenes que generen pérdidas operativas
        gestor.calcularPrecioVenta(smartphone, -0.05);
    }

    @Test
    public void testValoracionActivoEnBalance() {
        // 10 unidades a 800€ = 8000€ de activo
        assertEquals(8000.0, gestor.valorarActivoTotal(smartphone), 0.001);
    }

    // --- PRUEBAS DE OPERATIVA DE STOCK ---

    @Test
    public void testVentaDisminuyeStockCorrectamente() {
        gestor.realizarVenta(smartphone, 3);
        assertEquals(7, smartphone.getStock());
    }

    @Test(expected = ArithmeticException.class)
    public void testVentaExcesivaLanzaFallo() {
        // Intentar vender 11 cuando solo hay 10 (Simulación de fallo por defecto de stock)
        gestor.realizarVenta(smartphone, 11);
    }

    // --- PRUEBAS DE ALERTAS (VALORES LÍMITE) ---

    @Test
    public void testAlertaReposicionEnLimite() {
        // Vendemos 7 para que queden 3 (que es el stock mínimo)
        gestor.realizarVenta(smartphone, 7);
        // Según tu lógica de "Caja Negra (Borde)", el límite debe disparar la alerta [cite: 72]
        assertTrue("La alerta debería activarse cuando el stock es igual al mínimo", 
                    gestor.alertaReposicion(smartphone));
    }

    @Test
    public void testNoHayAlertaConStockSuficiente() {
        assertFalse(gestor.alertaReposicion(smartphone));
    }
}