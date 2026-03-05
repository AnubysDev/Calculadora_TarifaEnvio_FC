//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    class CalculadoraTarifaEnvio {

        /* Calcula la tarifa final de envío según el número de paquetes del pedido. */

        /***
         *
         * @author Francisco Miguel Casas Méndez
         * @param numPaquetes - Número de paquetes del envio
         * @param coste - coste base del envío
         * @param descuento - descuento en función del número de paquetes
         * @return
         */

        final int numPaquetes = 22;
        final double coste = 100;
        double resultado;
        double descuento;

        private double calcularPorcentajeDescuento() {
            descuento = coste * numPaquetes;
            return descuento;
        }


        public double calcularTarifa() {

            if (numPaquetes < 0 || coste < 0) {
                throw new IllegalArgumentException("El número de paquetes y el coste base deben ser positivos.");
            }

            if (numPaquetes > 20) {
                descuento = 0.25; // 25% de descuento en el envío
            } else if (numPaquetes > 10) {
                descuento = 0.15; // 15% de descuento
            } else if (numPaquetes > 5) {
                descuento = 0.05; // 5% de descuento
            } else {
                descuento = 0; // Sin descuento
            }

            return  resultado;
        }

        @Override
        public String toString() {
            return "CalculadoraTarifaEnvio{" +
                    "numPaquetes=" + numPaquetes +
                    ", coste=" + coste +
                    ", resultado=" + resultado +
                    ", descuento=" + descuento +
                    '}';
        }
    }

}
