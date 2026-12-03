public class Main {
    public static void main(String[] args) {
        System.out.println("=== Odómetro y Control de Kilometraje en Vehículos ===");

        Vehiculo auto = new Vehiculo("AD-418-KP", "Ford Escort 1.8 Ghia", 142500.0);
        System.out.println("--------------------------------------------------");
        System.out.println(auto.obtenerEstadoOdometro());

        System.out.println("--------------------------------------------------");
        auto.avanzar(85.5);
        auto.avanzar(120.0);

        System.out.println("--------------------------------------------------");
        auto.avanzar(-40.0);
        auto.avanzar(0.0);
        auto.avanzar(9500.0);

        System.out.println("--------------------------------------------------");
        System.out.printf("Lectura actual vía getKilometraje(): %.1f km%n", auto.getKilometraje());
        System.out.println(auto.obtenerEstadoOdometro());
    }
}