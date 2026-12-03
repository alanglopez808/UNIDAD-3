public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simulación de Termostato Inteligente ===");

        Termostato termostato = new Termostato(21.5, "AUTO");
        System.out.println("--------------------------------------------------");
        System.out.println(termostato.obtenerEstado());

        System.out.println("--------------------------------------------------");
        termostato.setTemperatura(24.0);
        termostato.setModoOperacion("FRIO");
        termostato.setTemperatura(15.0);
        termostato.setTemperatura(30.0);

        System.out.println("--------------------------------------------------");
        termostato.setTemperatura(12.0);
        termostato.setTemperatura(34.5);
        System.out.printf("Lectura segura actual (getTemperatura()): %.1f°C%n", termostato.getTemperatura());

        System.out.println("--------------------------------------------------");
        System.out.println(termostato.obtenerEstado());
    }
}