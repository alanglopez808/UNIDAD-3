public class Main {
    public static void main(String[] args) {
        System.out.println("=== Registro de Alumnos y Promedios Académicos ===");

        Estudiante alumno = new Estudiante("UCH-2026-041", "Martín Pereyra", 5);
        System.out.println("--------------------------------------------------");
        System.out.println(alumno.obtenerResumenAcademico());

        System.out.println("--------------------------------------------------");
        alumno.agregarNota(8.5);
        alumno.agregarNota(7.0);
        alumno.agregarNota(9.5);

        System.out.println("--------------------------------------------------");
        alumno.agregarNota(-1.5);
        alumno.agregarNota(11.0);
        alumno.agregarNota(10.0);

        System.out.println("--------------------------------------------------");
        System.out.printf("Promedio calculado: %.2f%n", alumno.calcularPromedio());
        System.out.println(alumno.obtenerResumenAcademico());
    }
}