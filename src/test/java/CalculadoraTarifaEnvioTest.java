import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de tests unitarios para CalculadoraTarifaEnvio
 * Implementa pruebas caja negra basadas en análisis de clases de equivalencia y valores límite
 * 
 * @author Francisco Miguel Casas Méndez
 */
class CalculadoraTarifaEnvioTest {
    
    private CalculadoraTarifaEnvio calculadora;
    
    /**
     * Método que se ejecuta antes de todos los tests
     * Inicializa los recursos compartidos
     */
    @BeforeAll
    static void setUpAll() {
        System.out.println("=== INICIANDO BATERÍA DE TESTS CALCULADORA TARIFA ENVÍO ===");
    }
    
    /**
     * Método que se ejecuta antes de cada test
     * Inicializa una nueva instancia de la calculadora
     */
    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifaEnvio();
    }
    
    /**
     * Método que se ejecuta después de cada test
     * Limpia los recursos utilizados
     */
    @AfterEach
    void tearDown() {
        calculadora = null;
    }
    
    /**
     * Método que se ejecuta después de todos los tests
     * Realiza limpieza final
     */
    @AfterAll
    static void tearDownAll() {
        System.out.println("=== FINALIZANDO BATERÍA DE TESTS CALCULADORA TARIFA ENVÍO ===");
    }
    
    // ==================== TESTS PARA SIN DESCUENTO (0-5 paquetes) ====================
    
    @Test
    @DisplayName("CP1: 0 paquetes, coste 100€ -> 100€ (sin descuento)")
    void testCalcularTarifa_CeroPaquetes_SinDescuento() {
        double resultado = calculadora.calcularTarifa(0, 100.0);
        assertEquals(100.0, resultado, 0.001, "Con 0 paquetes no debe aplicar descuento");
    }
    
    @Test
    @DisplayName("CP2: 5 paquetes, coste 100€ -> 100€ (sin descuento - límite superior)")
    void testCalcularTarifa_CincoPaquetes_SinDescuento() {
        double resultado = calculadora.calcularTarifa(5, 100.0);
        assertEquals(100.0, resultado, 0.001, "Con 5 paquetes no debe aplicar descuento");
    }
    
    // ==================== TESTS PARA 5% DESCUENTO (6-10 paquetes) ====================
    
    @Test
    @DisplayName("CP3: 6 paquetes, coste 100€ -> 95€ (5% descuento - límite inferior)")
    void testCalcularTarifa_SeisPaquetes_CincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(6, 100.0);
        assertEquals(95.0, resultado, 0.001, "Con 6 paquetes debe aplicar 5% de descuento");
    }
    
    @Test
    @DisplayName("CP4: 10 paquetes, coste 100€ -> 95€ (5% descuento - límite superior)")
    void testCalcularTarifa_DiezPaquetes_CincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(10, 100.0);
        assertEquals(95.0, resultado, 0.001, "Con 10 paquetes debe aplicar 5% de descuento");
    }
    
    // ==================== TESTS PARA 15% DESCUENTO (11-20 paquetes) ====================
    
    @Test
    @DisplayName("CP5: 11 paquetes, coste 100€ -> 85€ (15% descuento - límite inferior)")
    void testCalcularTarifa_OncePaquetes_QuincePorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(11, 100.0);
        assertEquals(85.0, resultado, 0.001, "Con 11 paquetes debe aplicar 15% de descuento");
    }
    
    @Test
    @DisplayName("CP6: 20 paquetes, coste 100€ -> 85€ (15% descuento - límite superior)")
    void testCalcularTarifa_VeintePaquetes_QuincePorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(20, 100.0);
        assertEquals(85.0, resultado, 0.001, "Con 20 paquetes debe aplicar 15% de descuento");
    }
    
    // ==================== TESTS PARA 25% DESCUENTO (21+ paquetes) ====================
    
    @Test
    @DisplayName("CP7: 21 paquetes, coste 100€ -> 75€ (25% descuento - límite inferior)")
    void testCalcularTarifa_VeintiunPaquetes_VeinticincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(21, 100.0);
        assertEquals(75.0, resultado, 0.001, "Con 21 paquetes debe aplicar 25% de descuento");
    }
    
    @Test
    @DisplayName("CP8: 25 paquetes, coste 100€ -> 75€ (25% descuento)")
    void testCalcularTarifa_VeinticincoPaquetes_VeinticincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(25, 100.0);
        assertEquals(75.0, resultado, 0.001, "Con 25 paquetes debe aplicar 25% de descuento");
    }
    
    // ==================== TESTS PARA EXCEPCIONES ====================
    
    @Test
    @DisplayName("CP9: -1 paquetes, coste 100€ -> IllegalArgumentException")
    void testCalcularTarifa_NumPaquetesNegativo_LanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculadora.calcularTarifa(-1, 100.0),
            "Debe lanzar IllegalArgumentException con número de paquetes negativo"
        );
        assertEquals("El número de paquetes y el coste base deben ser positivos", exception.getMessage());
    }
    
    @Test
    @DisplayName("CP10: 10 paquetes, coste -1€ -> IllegalArgumentException")
    void testCalcularTarifa_CosteBaseNegativo_LanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculadora.calcularTarifa(10, -1.0),
            "Debe lanzar IllegalArgumentException con coste base negativo"
        );
        assertEquals("El número de paquetes y el coste base deben ser positivos", exception.getMessage());
    }
    
    @Test
    @DisplayName("CP11: -1 paquetes, coste -1€ -> IllegalArgumentException")
    void testCalcularTarifa_AmbosParametrosNegativos_LanzaExcepcion() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> calculadora.calcularTarifa(-1, -1.0),
            "Debe lanzar IllegalArgumentException con ambos parámetros negativos"
        );
        assertEquals("El número de paquetes y el coste base deben ser positivos", exception.getMessage());
    }
    
    // ==================== TESTS ADICIONALES ====================
    
    @Test
    @DisplayName("CP12: 0 paquetes, coste 0€ -> 0€ (caso borde)")
    void testCalcularTarifa_CeroPaquetesCeroCoste_CeroResultado() {
        double resultado = calculadora.calcularTarifa(0, 0.0);
        assertEquals(0.0, resultado, 0.001, "Con 0 paquetes y 0 coste debe retornar 0");
    }
    
    @Test
    @DisplayName("Test adicional: 50 paquetes, coste 200€ -> 150€ (25% descuento)")
    void testCalcularTarifa_CincuentaPaquetes_DoscientosCoste_VeinticincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(50, 200.0);
        assertEquals(150.0, resultado, 0.001, "Con 50 paquetes y 200€ debe aplicar 25% de descuento");
    }
    
    @Test
    @DisplayName("Test adicional: 1 paquete, coste 50.50€ -> 50.50€ (sin descuento)")
    void testCalcularTarifa_UnPaquete_CincuentaCincuentaCoste_SinDescuento() {
        double resultado = calculadora.calcularTarifa(1, 50.50);
        assertEquals(50.50, resultado, 0.001, "Con 1 paquete no debe aplicar descuento");
    }
    
    // ==================== TESTS DE RENDIMIENTO Y LÍMITES ====================
    
    @Test
    @DisplayName("Test de límite: Número máximo de paquetes Integer.MAX_VALUE")
    void testCalcularTarifa_NumeroMaximoPaquetes_VeinticincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(Integer.MAX_VALUE, 100.0);
        assertEquals(75.0, resultado, 0.001, "Con número máximo de paquetes debe aplicar 25% de descuento");
    }
    
    @Test
    @DisplayName("Test de límite: Coste base máximo Double.MAX_VALUE")
    void testCalcularTarifa_CosteMaximo_VeinticincoPorcientoDescuento() {
        double resultado = calculadora.calcularTarifa(25, Double.MAX_VALUE);
        assertTrue(Double.isFinite(resultado), "El resultado debe ser finito incluso con coste máximo");
        assertTrue(resultado > 0, "El resultado debe ser positivo");
    }
}
