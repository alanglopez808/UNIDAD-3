public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = (titular == null || titular.isBlank()) ? "Titular sin asignar" : titular.trim();
        this.numeroCuenta = (numeroCuenta == null || numeroCuenta.isBlank()) ? "0000-0000-0000" : numeroCuenta.trim();
        this.saldo = (saldoInicial >= 0.0) ? saldoInicial : 0.0;
        if (saldoInicial < 0.0) {
            System.out.printf("  [CuentaBancaria] Saldo inicial negativo (%.2f) ajustado a $0,00.%n", saldoInicial);
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if (titular == null || titular.isBlank()) {
            System.out.println("  [CuentaBancaria] Cambio de titular rechazado: el nombre no puede estar vacío.");
            return;
        }
        this.titular = titular.trim();
        System.out.printf("  [CuentaBancaria] Titular actualizado a: %s%n", this.titular);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.isBlank() || numeroCuenta.trim().length() < 6) {
            System.out.println("  [CuentaBancaria] Cambio de número de cuenta rechazado: formato inválido.");
            return;
        }
        this.numeroCuenta = numeroCuenta.trim();
        System.out.println("  [CuentaBancaria] Número de cuenta actualizado correctamente.");
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double nuevoSaldo) {
        if (nuevoSaldo < 0.0) {
            System.out.printf("  [CuentaBancaria] Ajuste de saldo rechazado: no se permite saldo negativo (%.2f).%n",
                    nuevoSaldo);
            return;
        }
        this.saldo = nuevoSaldo;
        System.out.printf("  [CuentaBancaria] Saldo establecido en $%.2f.%n", this.saldo);
    }

    public boolean depositar(double monto) {
        if (monto <= 0.0) {
            System.out.printf("  [Depósito] Operación rechazada: el monto ($%.2f) debe ser mayor a $0,00.%n", monto);
            return false;
        }
        this.saldo += monto;
        System.out.printf("  [Depósito] Acreditados $%.2f. Saldo actual: $%.2f%n", monto, this.saldo);
        return true;
    }

    public boolean extraer(double monto) {
        if (monto <= 0.0) {
            System.out.printf("  [Extracción] Operación rechazada: el monto ($%.2f) debe ser mayor a $0,00.%n", monto);
            return false;
        }
        if (monto > this.saldo) {
            System.out.printf("  [Extracción] Fondos insuficientes: intentaste extraer $%.2f y el saldo es $%.2f.%n",
                    monto, this.saldo);
            return false;
        }
        this.saldo -= monto;
        System.out.printf("  [Extracción] Retirados $%.2f. Saldo restante: $%.2f%n", monto, this.saldo);
        return true;
    }

    public String obtenerResumenCuenta() {
        String cuentaEnmascarada = enmascararCuenta(this.numeroCuenta);
        return String.format("Titular: %s | Cuenta: %s | Saldo disponible: $%.2f",
                this.titular, cuentaEnmascarada, this.saldo);
    }

    private String enmascararCuenta(String cuenta) {
        if (cuenta == null || cuenta.length() <= 4) {
            return "****";
        }
        String ultimosDigitos = cuenta.substring(cuenta.length() - 4);
        return "****-****-" + ultimosDigitos;
    }
}