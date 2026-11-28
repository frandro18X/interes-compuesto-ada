
package interescompuesto;


public class SimulacionInteres {

    private final double capitalInicial;
    private final double tasaPorPeriodo;
    private final int periodos;

    public SimulacionInteres(double capitalInicial, double tasaPorPeriodo,
                            int periodos) {
        if (!Double.isFinite(capitalInicial) || capitalInicial < 0
                || !Double.isFinite(tasaPorPeriodo) || tasaPorPeriodo < 0
                || periodos < 0) {
            throw new IllegalArgumentException(
                    "Ingresa un capital, una tasa y un número de períodos válidos y no negativos.");
        }

        this.capitalInicial = capitalInicial;
        this.tasaPorPeriodo = tasaPorPeriodo;
        this.periodos = periodos;
    }

    public double getCapitalInicial() {
        return capitalInicial;
    }

    public double getTasaPorPeriodo() {
        return tasaPorPeriodo;
    }

    public int getPeriodos() {
        return periodos;
    }
}