package interescompuesto;

import java.util.Locale;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Locale formato = Locale.forLanguageTag("es-PE");

        try (Scanner teclado = new Scanner(System.in)) {
            System.out.println("===  INTERES COMPUESTO ===");

            System.out.print("Capital inicial en soles: ");
            double capital = Double.parseDouble(
                    teclado.nextLine().trim().replace(',', '.'));

            System.out.print("Tasa por periodo (%): ");
            double tasaPorcentual = Double.parseDouble(
                    teclado.nextLine().trim().replace(',', '.'));

            System.out.print("Numero de periodos: ");
            int periodos = Integer.parseInt(teclado.nextLine().trim());

            SimulacionInteres simulacion =
                    new SimulacionInteres(capital, tasaPorcentual / 100, periodos);
            CalculadoraInteres calculadora = new CalculadoraInteres();

            double saldoIterativo = calculadora.calcularSaldoIterativo(simulacion);

            try {
                double saldoRecursivo = calculadora.calcularSaldoRecursivo(simulacion);
                System.out.printf(formato, "%nSaldo recursivo: S/ %,.2f%n", saldoRecursivo);
            } catch (StackOverflowError error) {
                System.out.println("\nLa versión recursiva agotó la pila de llamadas.");
            }

            double interesGanado = calculadora.calcularInteresGanado(saldoIterativo, capital);
            System.out.printf(formato, "Saldo iterativo: S/ %,.2f%n", saldoIterativo);
            System.out.printf(formato, "Interes ganado: S/ %,.2f%n", interesGanado);

        } catch (NumberFormatException error) {
            System.out.println("Ingresa valores numéricos y un número entero de períodos.");
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}