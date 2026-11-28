package interescompuesto;

import java.util.Arrays;
import java.util.function.DoubleSupplier;
import org.junit.Test;

public class BenchmarkInteresTest {

    private static final int CALENTAMIENTO = 10;
    private static final int REPETICIONES = 20;
    private static volatile double ultimoSaldo;

    private final CalculadoraInteres calculadora = new CalculadoraInteres();

    @Test
    public void compararTiempos() {
        int[] cantidades = {100, 1_000, 10_000, 100_000};

        System.out.println("Periodos | Recursivo (ns)    | Iterativo (ns)");

        for (int periodos : cantidades) {
            // 0.00001 equivale a 0.001 % por periodo.
            SimulacionInteres simulacion =
                    new SimulacionInteres(1000, 0.00001, periodos);

            String recursivo;
            try {
                recursivo = Long.toString(medirMediana(
                        () -> calculadora.calcularSaldoRecursivo(simulacion)));
            } catch (StackOverflowError error) {
                recursivo = "StackOverflowError";
            }

            long iterativo = medirMediana(
                    () -> calculadora.calcularSaldoIterativo(simulacion));

            System.out.printf("%8d | %17s | %14d%n",
                    periodos, recursivo, iterativo);
        }
    }

    private long medirMediana(DoubleSupplier calculo) {
        for (int i = 0; i < CALENTAMIENTO; i++) {
            ultimoSaldo = calculo.getAsDouble();
        }

        long[] tiempos = new long[REPETICIONES];

        for (int i = 0; i < REPETICIONES; i++) {
            long inicio = System.nanoTime();
            double saldo = calculo.getAsDouble();
            long fin = System.nanoTime();

            ultimoSaldo = saldo;
            tiempos[i] = fin - inicio;
        }

        Arrays.sort(tiempos);
        int mitad = tiempos.length / 2;
        return (tiempos[mitad - 1] + tiempos[mitad]) / 2;
    }
}