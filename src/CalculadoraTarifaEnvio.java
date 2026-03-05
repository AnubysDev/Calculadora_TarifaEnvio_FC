/**
 * Clase que calcula la tarifa de envío en una tienda online
 * aplicando descuentos según el número de paquetes del pedido.
 * 
 * @author Francisco Miguel Casas Méndez
 */
public class CalculadoraTarifaEnvio {
    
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
        if (numPaquetes < 0 || costeBase < 0) {
            throw new IllegalArgumentException("El número de paquetes y el coste base deben ser positivos");
        }
        
        double descuento;
        if (numPaquetes > 20) {
            descuento = 0.25; // 25% de descuento en el envío
        } else if (numPaquetes > 10) {
            descuento = 0.15; // 15% de descuento
        } else if (numPaquetes > 5) {
            descuento = 0.05; // 5% de descuento
        } else {
            descuento = 0; // Sin descuento
        }
        
        return costeBase - (costeBase * descuento);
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
