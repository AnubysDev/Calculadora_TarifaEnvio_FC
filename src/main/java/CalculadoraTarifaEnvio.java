/**
 * Clase que calcula la tarifa de envío en una tienda online
 * aplicando descuentos según el número de paquetes del pedido.
 * 
 * @author Francisco Miguel Casas Méndez
 */
public class CalculadoraTarifaEnvio {
    
    // Constantes para los porcentajes de descuento
    private static final double DESCUENTO_MAXIMO = 0.25;  // 25% para más de 20 paquetes
    private static final double DESCUENTO_MEDIO = 0.15;   // 15% para más de 10 paquetes
    private static final double DESCUENTO_MINIMO = 0.05;  // 5% para más de 5 paquetes
    private static final double SIN_DESCUENTO = 0.0;      // 0% para 5 o menos paquetes
    
    // Constantes para los límites de paquetes
    private static final int LIMITE_DESCUENTO_MAXIMO = 20;
    private static final int LIMITE_DESCUENTO_MEDIO = 10;
    private static final int LIMITE_DESCUENTO_MINIMO = 5;
    
    /**
     * Valida que los parámetros de entrada sean positivos.
     * 
     * @param numPaquetes Número de paquetes a validar
     * @param costeBase Coste base a validar
     * @throws IllegalArgumentException Si algún parámetro es negativo
     */
    private void validarEntradas(int numPaquetes, double costeBase) {
        if (numPaquetes < 0 || costeBase < 0) {
            throw new IllegalArgumentException("El número de paquetes y el coste base deben ser positivos");
        }
    }
    
    /**
     * Calcula el porcentaje de descuento según el número de paquetes.
     * 
     * @param numPaquetes Número de paquetes del pedido
     * @return Porcentaje de descuento a aplicar
     */
    private double calcularPorcentajeDescuento(int numPaquetes) {
        if (numPaquetes > LIMITE_DESCUENTO_MAXIMO) {
            return DESCUENTO_MAXIMO;
        } else if (numPaquetes > LIMITE_DESCUENTO_MEDIO) {
            return DESCUENTO_MEDIO;
        } else if (numPaquetes > LIMITE_DESCUENTO_MINIMO) {
            return DESCUENTO_MINIMO;
        } else {
            return SIN_DESCUENTO;
        }
    }
    
    /**
     * Calcula la tarifa final de envío según el número de paquetes del pedido.
     * Aplica diferentes descuentos según los siguientes tramos:
     * - Más de 20 paquetes: 25% de descuento
     * - Más de 10 paquetes: 15% de descuento  
     * - Más de 5 paquetes: 5% de descuento
     * - 5 o menos paquetes: sin descuento
     * 
     * @param numPaquetes Número de paquetes del pedido (debe ser positivo)
     * @param costeBase Coste base del envío (debe ser positivo)
     * @return Tarifa final de envío después de aplicar el descuento correspondiente
     * @throws IllegalArgumentException Si el número de paquetes o el coste base son negativos
     */
    public double calcularTarifa(int numPaquetes, double costeBase) {
        validarEntradas(numPaquetes, costeBase);
        
        double porcentajeDescuento = calcularPorcentajeDescuento(numPaquetes);
        
        return costeBase - (costeBase * porcentajeDescuento);
    }
    
    /**
     * Método principal para probar el funcionamiento de la calculadora de tarifas.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        CalculadoraTarifaEnvio calculadora = new CalculadoraTarifaEnvio();
        
        // Casos de prueba para demostrar el funcionamiento
        System.out.println("=== PRUEBAS DE CALCULADORA DE TARIFA DE ENVÍO ===");
        
        // Caso 1: 3 paquetes (sin descuento)
        double resultado1 = calculadora.calcularTarifa(3, 100.0);
        System.out.println("3 paquetes, coste 100€: " + resultado1 + "€ (sin descuento)");
        
        // Caso 2: 8 paquetes (5% descuento)
        double resultado2 = calculadora.calcularTarifa(8, 100.0);
        System.out.println("8 paquetes, coste 100€: " + resultado2 + "€ (5% descuento)");
        
        // Caso 3: 15 paquetes (15% descuento)
        double resultado3 = calculadora.calcularTarifa(15, 100.0);
        System.out.println("15 paquetes, coste 100€: " + resultado3 + "€ (15% descuento)");
        
        // Caso 4: 25 paquetes (25% descuento)
        double resultado4 = calculadora.calcularTarifa(25, 100.0);
        System.out.println("25 paquetes, coste 100€: " + resultado4 + "€ (25% descuento)");
        
        // Caso 5: Probar excepción con valor negativo
        try {
            calculadora.calcularTarifa(-5, 100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Excepción capturada correctamente: " + e.getMessage());
        }
    }
}
