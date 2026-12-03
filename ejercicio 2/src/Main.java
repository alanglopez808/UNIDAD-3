public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestión de Empleados y Salarios ===");

        Empleado empleado = new Empleado("Lucía Fernández", "38452910", 650000.0);
        System.out.println("--------------------------------------------------");
        System.out.println(empleado.obtenerFichaEmpleado());

        System.out.println("--------------------------------------------------");
        empleado.actualizarSalario(12.5);
        System.out.printf("Consulta vía getSalario(): $%.2f%n", empleado.getSalario());

        System.out.println("--------------------------------------------------");
        empleado.actualizarSalario(-5.0);
        empleado.actualizarSalario(0.0);
        empleado.actualizarSalario(350.0);

        System.out.println("--------------------------------------------------");
        System.out.println(empleado.obtenerFichaEmpleado());
    }
}