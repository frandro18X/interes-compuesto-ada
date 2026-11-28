package interescompuesto;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class CalculadoraInteresTest {

    private static final double TOLERANCIA = 0.000001;
    private final CalculadoraInteres calculadora = new CalculadoraInteres();

    @Test
    public void calculaInteresCompuestoEnDosPeriodos() {
        SimulacionInteres simulacion = new SimulacionInteres(1000, 0.05, 2);

        double recursivo = calculadora.calcularSaldoRecursivo(simulacion);
        double iterativo = calculadora.calcularSaldoIterativo(simulacion);

        assertEquals(1102.50, recursivo, TOLERANCIA);
        assertEquals(1102.50, iterativo, TOLERANCIA);
        assertEquals(102.50,
                calculadora.calcularInteresGanado(iterativo, 1000), TOLERANCIA);
    }

    @Test
    public void conservaElCapitalConCeroPeriodos() {
        SimulacionInteres simulacion = new SimulacionInteres(1000, 0.05, 0);

        assertEquals(1000, calculadora.calcularSaldoRecursivo(simulacion), TOLERANCIA);
        assertEquals(1000, calculadora.calcularSaldoIterativo(simulacion), TOLERANCIA);
    }

    @Test
    public void conservaElCapitalConTasaCero() {
        SimulacionInteres simulacion = new SimulacionInteres(1000, 0, 2);

        assertEquals(1000, calculadora.calcularSaldoRecursivo(simulacion), TOLERANCIA);
        assertEquals(1000, calculadora.calcularSaldoIterativo(simulacion), TOLERANCIA);
    }
}