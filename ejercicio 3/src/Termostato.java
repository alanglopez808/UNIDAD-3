public class Termostato {
    private static final double TEMP_MINIMA = 15.0;
    private static final double TEMP_MAXIMA = 30.0;

    private double temperaturaActual;
    private String modoOperacion;

    public Termostato(double temperaturaInicial, String modoOperacion) {
        this.modoOperacion = normalizarModo(modoOperacion);
        if (esTemperaturaValida(temperaturaInicial)) {
            this.temperaturaActual = temperaturaInicial;
        } else {
            this.temperaturaActual = 22.0;
            System.out.printf("  [Termostato] Advertencia: temperatura inicial (%.1f°C) fuera de rango (%.1f°C - %.1f°C). Se ajusta a 22,0°C.%n",
                    temperaturaInicial, TEMP_MINIMA, TEMP_MAXIMA);
        }
    }

    private boolean esTemperaturaValida(double temp) {
        return !Double.isNaN(temp) && !Double.isInfinite(temp)
                && temp >= TEMP_MINIMA && temp <= TEMP_MAXIMA;
    }

    private String normalizarModo(String modo) {
        if (modo == null || modo.isBlank()) {
            return "AUTO";
        }
        String limpio = modo.trim().toUpperCase();
        return switch (limpio) {
            case "FRIO", "FRÍO", "COOL" -> "FRÍO";
            case "CALOR", "HEAT" -> "CALOR";
            case "ECO" -> "ECO";
            default -> "AUTO";
        };
    }

    public double getTemperatura() {
        return temperaturaActual;
    }

    public String getModoOperacion() {
        return modoOperacion;
    }

    public boolean setTemperatura(double nuevaTemperatura) {
        if (!esTemperaturaValida(nuevaTemperatura)) {
            System.out.printf("  [Advertencia Termostato] Temperatura %.1f°C rechazada: debe estar entre %.1f°C y %.1f°C. Se mantiene en %.1f°C.%n",
                    nuevaTemperatura, TEMP_MINIMA, TEMP_MAXIMA, this.temperaturaActual);
            return false;
        }
        this.temperaturaActual = nuevaTemperatura;
        System.out.printf("  [Termostato] Temperatura actualizada a %.1f°C (Modo: %s).%n",
                this.temperaturaActual, this.modoOperacion);
        return true;
    }

    public void setModoOperacion(String nuevoModo) {
        String modoAnterior = this.modoOperacion;
        this.modoOperacion = normalizarModo(nuevoModo);
        System.out.printf("  [Termostato] Modo cambiado de %s a %s (Temp: %.1f°C).%n",
                modoAnterior, this.modoOperacion, this.temperaturaActual);
    }

    public String obtenerEstado() {
        return String.format("Estado del Termostato -> Temperatura: %.1f°C | Modo: %s | Rango seguro: [%.1f°C .. %.1f°C]",
                this.temperaturaActual, this.modoOperacion, TEMP_MINIMA, TEMP_MAXIMA);
    }
}