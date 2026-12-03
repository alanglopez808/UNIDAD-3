public class Main {
    public static void main(String[] args) {
        System.out.println("=== Control de Acceso a Sala de Cine VIP ===");

        ClienteCine clienteVipMayor = new ClienteCine("Sofía Gómez", 24, true);
        ClienteCine clienteVipMenor = new ClienteCine("Tomás Herrera", 16, true);
        ClienteCine clienteEstandarMayor = new ClienteCine("Carla Ruiz", 21, false);

        System.out.println("--------------------------------------------------");
        clienteVipMayor.mostrarDiagnosticoAcceso();

        System.out.println("--------------------------------------------------");
        clienteVipMenor.mostrarDiagnosticoAcceso();
        clienteVipMenor.setEdad(-3);
        clienteVipMenor.setEdad(12);
        clienteVipMenor.setEdad(18);
        clienteVipMenor.mostrarDiagnosticoAcceso();

        System.out.println("--------------------------------------------------");
        clienteEstandarMayor.mostrarDiagnosticoAcceso();
        clienteEstandarMayor.setTieneMembresiaVip(true);
        clienteEstandarMayor.mostrarDiagnosticoAcceso();
    }
}