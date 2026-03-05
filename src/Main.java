//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    class CalculadoraTarifaEnvio {

        /* Calcula la tarifa final de envío según el número de paquetes del pedido. */

        /***
         *
         * @author Francisco Miguel Casas Méndez
         * @param n
         * @param c
         * @return
         */

        int n;
        double c;
        double resultado;

        public double calcularTarifa() {

            if (n < 0 || c < 0) {
                throw new IllegalArgumentException("El número de paquetes y el coste base deben ser positivos.");
            }

            double d;

            if (n > 20) {
                d = 0.25; // 25% de descuento en el envío
            } else if (n > 10) {
                d = 0.15; // 15% de descuento
            } else if (n > 5) {
                d = 0.05; // 5% de descuento
            } else {
                d = 0; // Sin descuento
            }

            return  resultado=c - (c * d);
        }

    }

}
