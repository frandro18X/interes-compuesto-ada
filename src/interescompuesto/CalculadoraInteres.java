
package interescompuesto;

public class CalculadoraInteres {

    public double calcularSaldoRecursivo(SimulacionInteres simulacion) {
        double factor = 1 + simulacion.getTasaPorPeriodo();
        return calcularRecursivo(simulacion.getCapitalInicial(),
                factor, simulacion.getPeriodos());
    }

    private double calcularRecursivo(double capital, double factor, int periodos) {
        // Con cero períodos, el saldo es el capital inicial.
        if (periodos == 0) {
            return capital;
        }

        double saldoAnterior = calcularRecursivo(capital, factor, periodos - 1);
        return saldoAnterior * factor;
    }

    public double calcularSaldoIterativo(SimulacionInteres simulacion) {
        double saldo = simulacion.getCapitalInicial();
        double factor = 1 + simulacion.getTasaPorPeriodo();

        // Aplica el interés una vez por período.
        for (int periodo = 0; periodo < simulacion.getPeriodos(); periodo++) {
            saldo *= factor;
        }

        return saldo;
    }

    public double calcularInteresGanado(double saldoFinal, double capitalInicial) {
        return saldoFinal - capitalInicial;
    }
}