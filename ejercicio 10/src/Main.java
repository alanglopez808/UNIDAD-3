public class Main {
    public static void main(String[] args) {
        System.out.println("=== Billetera Virtual y Límites de Transferencia ===");

        BilleteraVirtual billetera = new BilleteraVirtual("alan.lopez.mp", 350000.0, 120000.0, "2026");
        System.out.println("--------------------------------------------------");
        System.out.println(billetera.obtenerEstadoBilletera());

        System.out.println("--------------------------------------------------");
        billetera.transferir(45000.0);
        billetera.transferir(90000.0);
        billetera.transferir(500000.0);

        System.out.println("--------------------------------------------------");
        billetera.actualizarLimiteDiario(250000.0, "0000");
        billetera.actualizarLimiteDiario(250000.0, "2026");
        billetera.transferir(80000.0);

        System.out.println("--------------------------------------------------");
        System.out.println(billetera.obtenerEstadoBilletera());
    }
}