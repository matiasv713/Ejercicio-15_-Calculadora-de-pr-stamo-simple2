/**
 * Logica de la calculadora de prestamo.
 *
 * Cada metodo corresponde a un modulo del ejercicio y lo implementa un
 * integrante distinto en su propia rama. El proyecto base llega a main con
 * los cuerpos vacios: cada quien reemplaza unicamente el suyo.
 *
 * Formula comun (tasa anual prorrateada por meses):
 *     interes = prestamo * (tasaAnual / 100) * (meses / 12)
 */
public class CalculadoraPrestamo {

    /** Plazos que se comparan en el modulo 4. */
    public static final int[] PLAZOS_COMPARACION = {6, 12, 24};

    /**
     * Modulo 1 - Interes simple.
     * Rama: feature/interes-simple
     * Responsable: Matias Torres
     *
     * @return el interes generado por el prestamo.
     */
    public static double calcularInteresSimple(double prestamo, double tasaAnual, int meses) {
        double interes = prestamo * (tasaAnual / 100.0) * (meses / 12.0);
        return redondear(interes);
    }

    /**
     * Modulo 2 - Total a pagar.
     * Rama: feature/total-a-pagar
     * Responsable: Gabriela Ponce
     *
     * @return el prestamo mas el interes generado.
     */
    public static double calcularTotalAPagar(double prestamo, double tasaAnual, int meses) {
        double interes = prestamo * (tasaAnual / 100.0) * (meses / 12.0); return redondear(prestamo + interes);
    }

    /**
     * Modulo 3 - Cuota mensual.
     * Rama: feature/cuota-mensual
     * Responsable: Valentina Caballero
     *
     * @return el valor aproximado de cada cuota mensual.
     */
      public static double calcularCuotaMensual(double prestamo, double tasaAnual, int meses) {
    double interes = prestamo * (tasaAnual / 100.0) * (meses / 12.0);
    double total = prestamo + interes;
    return redondear(total / meses);
}

     /**
     * Modulo 4 - Comparacion de cuotas por plazo.
     * Rama: feature/comparar-plazos
     * Responsable: Matias Torres
     *
     * @return una cuota por cada plazo de PLAZOS_COMPARACION, en el mismo orden.
     */
    public static double[] compararCuotasPorPlazo(double prestamo, double tasaAnual, int meses) {
        double[] cuotas = new double[PLAZOS_COMPARACION.length];
        for (int i = 0; i < PLAZOS_COMPARACION.length; i++) {
            int plazo = PLAZOS_COMPARACION[i];
            double interes = prestamo * (tasaAnual / 100.0) * (plazo / 12.0);
            double total = prestamo + interes;
            cuotas[i] = redondear(total / plazo);
        }
        return cuotas;
    }

    /** Redondea a dos decimales, que es lo que se muestra en pantalla. */
    public static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
