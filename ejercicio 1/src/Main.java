public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simulación de Cuenta Bancaria Segura ===");

        CuentaBancaria cuenta = new CuentaBancaria("Alan López", "0014-8820-3941", 50000.0);
        System.out.println("--------------------------------------------------");
        System.out.println(cuenta.obtenerResumenCuenta());

        System.out.println("--------------------------------------------------");
        cuenta.depositar(25000.0);
        cuenta.depositar(-1500.0);

        System.out.println("--------------------------------------------------");
        cuenta.extraer(18000.0);
        cuenta.extraer(120000.0);
        cuenta.extraer(0.0);

        System.out.println("--------------------------------------------------");
        cuenta.setSaldo(-500.0);
        cuenta.setTitular("Alan Gabriel López");
        System.out.println(cuenta.obtenerResumenCuenta());
    }
}