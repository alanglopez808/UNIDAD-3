public class Empleado {
    private String nombre;
    private String dni;
    private double salario;

    public Empleado(String nombre, String dni, double salarioInicial) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Empleado sin nombre" : nombre.trim();
        this.dni = (dni == null || dni.isBlank()) ? "00000000" : dni.trim();
        this.salario = validarSalarioInicial(salarioInicial);
    }

    private double validarSalarioInicial(double salarioInicial) {
        if (salarioInicial < 0.0) {
            System.out.printf("  [%s] Salario inicial negativo (%.2f) rechazado; se asigna $0,00.%n",
                    this.nombre, salarioInicial);
            return 0.0;
        }
        return salarioInicial;
    }

    private double calcularMontoAumento(double porcentajeAumento) {
        return this.salario * (porcentajeAumento / 100.0);
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public double getSalario() {
        return salario;
    }

    public boolean actualizarSalario(double porcentajeAumento) {
        if (porcentajeAumento <= 0.0) {
            System.out.printf("  [%s] Actualización rechazada: el porcentaje de aumento (%.2f%%) debe ser mayor a 0%%.%n",
                    this.nombre, porcentajeAumento);
            return false;
        }
        if (porcentajeAumento > 200.0) {
            System.out.printf("  [%s] Actualización rechazada: aumento del %.2f%% excede el límite permitido (200%%).%n",
                    this.nombre, porcentajeAumento);
            return false;
        }

        double montoAumento = calcularMontoAumento(porcentajeAumento);
        this.salario += montoAumento;
        System.out.printf("  [%s] Aumento aplicado (+%.2f%% / +$%.2f). Nuevo salario: $%.2f%n",
                this.nombre, porcentajeAumento, montoAumento, this.salario);
        return true;
    }

    public String obtenerFichaEmpleado() {
        return String.format("Empleado: %s | DNI: %s | Salario actual: $%.2f",
                this.nombre, this.dni, this.salario);
    }
}