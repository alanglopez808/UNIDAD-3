public class BilleteraVirtual {
    private static final double LIMITE_MINIMO = 1000.0;
    private static final double LIMITE_MAXIMO = 5000000.0;

    private String alias;
    private double saldo;
    private double limiteDiarioTransferencia;
    private double transferidoHoy;
    private final String pinTitularidad;

    public BilleteraVirtual(String alias, double saldoInicial, double limiteDiarioInicial, String pinTitularidad) {
        this.alias = (alias == null || alias.isBlank()) ? "billetera.mp" : alias.trim().toLowerCase();
        this.saldo = (saldoInicial >= 0.0) ? saldoInicial : 0.0;
        this.pinTitularidad = (pinTitularidad == null || pinTitularidad.isBlank()) ? "1234" : pinTitularidad.trim();
        this.limiteDiarioTransferencia = (limiteDiarioInicial >= LIMITE_MINIMO && limiteDiarioInicial <= LIMITE_MAXIMO)
                ? limiteDiarioInicial
                : 150000.0;
        this.transferidoHoy = 0.0;
    }

    public String getAlias() {
        return alias;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteDiarioTransferencia() {
        return limiteDiarioTransferencia;
    }

    public double getDisponibleHoy() {
        return Math.max(0.0, this.limiteDiarioTransferencia - this.transferidoHoy);
    }

    public boolean depositar(double monto) {
        if (Double.isNaN(monto) || Double.isInfinite(monto) || monto <= 0.0) {
            System.out.printf("  [Ingreso | %s] Monto inválido ($%.2f): debe ser mayor a $0,00.%n", this.alias, monto);
            return false;
        }
        this.saldo += monto;
        System.out.printf("  [Ingreso | %s] Acreditados $%.2f. Saldo actual: $%.2f%n", this.alias, monto, this.saldo);
        return true;
    }

    public boolean actualizarLimiteDiario(double nuevoLimite, String pinIngresado) {
        if (pinIngresado == null || !this.pinTitularidad.equals(pinIngresado.trim())) {
            System.out.printf("  [Seguridad | %s] Cambio de límite rechazado: validación de titularidad fallida.%n",
                    this.alias);
            return false;
        }
        if (Double.isNaN(nuevoLimite) || Double.isInfinite(nuevoLimite)
                || nuevoLimite < LIMITE_MINIMO || nuevoLimite > LIMITE_MAXIMO) {
            System.out.printf("  [Seguridad | %s] Nuevo límite ($%.2f) rechazado: debe estar entre $%.2f y $%.2f.%n",
                    this.alias, nuevoLimite, LIMITE_MINIMO, LIMITE_MAXIMO);
            return false;
        }

        this.limiteDiarioTransferencia = nuevoLimite;
        System.out.printf("  [Seguridad | %s] Límite diario actualizado a $%.2f (Disponible hoy: $%.2f).%n",
                this.alias, this.limiteDiarioTransferencia, getDisponibleHoy());
        return true;
    }

    public boolean transferir(double monto) {
        if (Double.isNaN(monto) || Double.isInfinite(monto) || monto <= 0.0) {
            System.out.printf("  [Transferencia | %s] Rechazada: el monto ($%.2f) debe ser mayor a $0,00.%n",
                    this.alias, monto);
            return false;
        }
        if (monto > this.saldo) {
            System.out.printf("  [Transferencia | %s] Rechazada: saldo insuficiente (solicitado $%.2f / saldo $%.2f).%n",
                    this.alias, monto, this.saldo);
            return false;
        }
        double disponibleHoy = getDisponibleHoy();
        if (monto > disponibleHoy) {
            System.out.printf("  [Transferencia | %s] Rechazada: supera el límite diario disponible ($%.2f de $%.2f).%n",
                    this.alias, disponibleHoy, this.limiteDiarioTransferencia);
            return false;
        }

        this.saldo -= monto;
        this.transferidoHoy += monto;
        System.out.printf("  [Transferencia | %s] Enviados $%.2f. Saldo restante: $%.2f | Disponible hoy: $%.2f%n",
                this.alias, monto, this.saldo, getDisponibleHoy());
        return true;
    }

    public String obtenerEstadoBilletera() {
        return String.format("Alias: %s | Saldo: $%.2f | Límite diario: $%.2f | Disponible hoy: $%.2f",
                this.alias, this.saldo, this.limiteDiarioTransferencia, getDisponibleHoy());
    }
}