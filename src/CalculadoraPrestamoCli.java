import java.util.Locale;
import java.util.Scanner;

/**
 * Interfaz de consola: menu, captura de datos y presentacion de resultados.
 */
public class CalculadoraPrestamoCli {

    private final Scanner scanner;

    public CalculadoraPrestamoCli() {
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Seleccione una opcion: ");
            System.out.println();
            switch (opcion) {
                case 1:
                    opcionInteresSimple();
                    break;
                case 2:
                    opcionTotalAPagar();
                    break;
                case 3:
                    opcionCuotaMensual();
                    break;
                case 4:
                    opcionCompararPlazos();
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion invalida. Elija un numero del 1 al 5.");
                    break;
            }
            System.out.println();
        }
        System.out.println("Gracias por usar la calculadora de prestamo.");
        scanner.close();
    }

    private void mostrarMenu() {
        System.out.println("=== Calculadora de Prestamo ===");
        System.out.println();
        System.out.println("1. Calcular interes simple");
        System.out.println("2. Calcular total a pagar");
        System.out.println("3. Calcular cuota mensual");
        System.out.println("4. Comparar cuotas por plazo");
        System.out.println("5. Salir");
        System.out.println();
    }

    private void opcionInteresSimple() {
        double prestamo = leerPositivo("Ingrese el valor del prestamo: ");
        double tasa = leerNoNegativo("Ingrese la tasa de interes anual (%): ");
        int meses = leerMeses("Ingrese el numero de meses: ");
        double interes = CalculadoraPrestamo.calcularInteresSimple(prestamo, tasa, meses);
        mostrar("Interes generado", interes);
    }

    private void opcionTotalAPagar() {
        double prestamo = leerPositivo("Ingrese el valor del prestamo: ");
        double tasa = leerNoNegativo("Ingrese la tasa de interes anual (%): ");
        int meses = leerMeses("Ingrese el numero de meses: ");
        double total = CalculadoraPrestamo.calcularTotalAPagar(prestamo, tasa, meses);
        mostrar("Total a pagar", total);
    }

    private void opcionCuotaMensual() {
        double prestamo = leerPositivo("Ingrese el valor del prestamo: ");
        double tasa = leerNoNegativo("Ingrese la tasa de interes anual (%): ");
        int meses = leerMeses("Ingrese el numero de meses: ");
        double cuota = CalculadoraPrestamo.calcularCuotaMensual(prestamo, tasa, meses);
        mostrar("Cuota mensual", cuota);
    }

    private void opcionCompararPlazos() {
        double prestamo = leerPositivo("Ingrese el valor del prestamo: ");
        double tasa = leerNoNegativo("Ingrese la tasa de interes anual (%): ");
        int meses = leerMeses("Ingrese el plazo en meses: ");
        double[] cuotas = CalculadoraPrestamo.compararCuotasPorPlazo(prestamo, tasa, meses);
        int[] plazos = CalculadoraPrestamo.PLAZOS_COMPARACION;

        System.out.println("Comparacion de cuotas:");
        for (int i = 0; i < plazos.length; i++) {
            System.out.printf(Locale.US, "%d meses -> $%.2f%n", plazos[i], cuotas[i]);
        }
    }

    private void mostrar(String etiqueta, double valor) {
        System.out.printf(Locale.US, "%s: $%.2f%n", etiqueta, valor);
    }

    private int leerEntero(String mensaje) {
        while (true) {
            String linea = leerLinea(mensaje);
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido. Escriba un numero entero.");
            }
        }
    }

    private double leerPositivo(String mensaje) {
        while (true) {
            double valor = leerDecimal(mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El valor debe ser mayor que cero.");
        }
    }

    private double leerNoNegativo(String mensaje) {
        while (true) {
            double valor = leerDecimal(mensaje);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("La tasa no puede ser negativa.");
        }
    }

    private int leerMeses(String mensaje) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El numero de meses debe ser mayor que cero.");
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            String linea = leerLinea(mensaje);
            try {
                return Double.parseDouble(linea.replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Valor invalido. Escriba un numero, por ejemplo 1000000.");
            }
        }
    }

    private String leerLinea(String mensaje) {
        System.out.print(mensaje);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Entrada finalizada. Cerrando la calculadora.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }
}
