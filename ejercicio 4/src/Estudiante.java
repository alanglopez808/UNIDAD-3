import java.util.Arrays;

public class Estudiante {
    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 10.0;

    private final String legajo;
    private String nombre;
    private final double[] notas;
    private int cantidadNotas;

    public Estudiante(String legajo, String nombre, int capacidadMaximaNotas) {
        this.legajo = (legajo == null || legajo.isBlank()) ? "LEG-000" : legajo.trim();
        this.nombre = (nombre == null || nombre.isBlank()) ? "Estudiante sin nombre" : nombre.trim();
        int capacidad = Math.max(1, capacidadMaximaNotas);
        this.notas = new double[capacidad];
        this.cantidadNotas = 0;
    }

    public String getLegajo() {
        return legajo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidadNotas() {
        return cantidadNotas;
    }

    public double[] getNotas() {
        return Arrays.copyOf(this.notas, this.cantidadNotas);
    }

    public boolean agregarNota(double nota) {
        if (Double.isNaN(nota) || Double.isInfinite(nota) || nota < NOTA_MINIMA || nota > NOTA_MAXIMA) {
            System.out.printf("  [%s] Calificación %.2f rechazada: debe estar entre %.1f y %.1f.%n",
                    this.nombre, nota, NOTA_MINIMA, NOTA_MAXIMA);
            return false;
        }
        if (this.cantidadNotas >= this.notas.length) {
            System.out.printf("  [%s] Calificación %.2f rechazada: se alcanzó el límite de %d notas.%n",
                    this.nombre, nota, this.notas.length);
            return false;
        }
        this.notas[this.cantidadNotas] = nota;
        this.cantidadNotas++;
        System.out.printf("  [%s] Nota %.2f registrada correctamente (%d/%d cargadas).%n",
                this.nombre, nota, this.cantidadNotas, this.notas.length);
        return true;
    }

    public double calcularPromedio() {
        if (this.cantidadNotas == 0) {
            return 0.0;
        }
        double suma = 0.0;
        for (int i = 0; i < this.cantidadNotas; i++) {
            suma += this.notas[i];
        }
        return suma / this.cantidadNotas;
    }

    public String obtenerResumenAcademico() {
        double promedio = calcularPromedio();
        String estado = (this.cantidadNotas == 0)
                ? "Sin calificaciones"
                : (promedio >= 6.0 ? "Aprobado" : "En recuperatorio / Desaprobado");
        return String.format("Legajo: %s | Alumno: %s | Notas cargadas: %d | Promedio: %.2f (%s)",
                this.legajo, this.nombre, this.cantidadNotas, promedio, estado);
    }
}