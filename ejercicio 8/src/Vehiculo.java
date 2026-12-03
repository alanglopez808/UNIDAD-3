public class Vehiculo {
    private static final double MAX_KM_POR_TRAMO = 5000.0;

    private final String patente;
    private String modelo;
    private double kilometrajeAcumulado;

    public Vehiculo(String patente, String modelo, double kilometrajeInicial) {
        this.patente = (patente == null || patente.isBlank()) ? "SIN-PATENTE" : patente.trim().toUpperCase();
        this.modelo = (modelo == null || modelo.isBlank()) ? "Vehículo genérico" : modelo.trim();
        this.kilometrajeAcumulado = validarKilometrajeInicial(kilometrajeInicial);
    }

    private double validarKilometrajeInicial(double kilometrajeInicial) {
        if (Double.isNaN(kilometrajeInicial) || Double.isInfinite(kilometrajeInicial) || kilometrajeInicial < 0.0) {
            System.out.printf("  [%s] Kilometraje inicial inválido (%.1f km) rechazado; se inicia en 0,0 km.%n",
                    this.patente, kilometrajeInicial);
            return 0.0;
        }
        return kilometrajeInicial;
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }

    public double getKilometraje() {
        return kilometrajeAcumulado;
    }

    public boolean avanzar(double kilometros) {
        if (Double.isNaN(kilometros) || Double.isInfinite(kilometros) || kilometros <= 0.0) {
            System.out.printf("  [Odómetro | %s] Avance rechazado: los kilómetros (%.1f km) deben ser mayores a 0,0 km.%n",
                    this.patente, kilometros);
            return false;
        }
        if (kilometros > MAX_KM_POR_TRAMO) {
            System.out.printf("  [Odómetro | %s] Avance rechazado: %.1f km supera el máximo por trayecto (%.1f km).%n",
                    this.patente, kilometros, MAX_KM_POR_TRAMO);
            return false;
        }

        this.kilometrajeAcumulado += kilometros;
        System.out.printf("  [Odómetro | %s] Trayecto registrado (+%.1f km). Total acumulado: %.1f km%n",
                this.patente, kilometros, this.kilometrajeAcumulado);
        return true;
    }

    public String obtenerEstadoOdometro() {
        return String.format("Patente: %s | Modelo: %s | Odómetro: %.1f km",
                this.patente, this.modelo, this.kilometrajeAcumulado);
    }
}