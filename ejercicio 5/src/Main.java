public class Main {
    public static void main(String[] args) {
        System.out.println("=== Inventario de Productos y Stock Protegido ===");

        Producto producto = new Producto("ALM-104", "Yerba Mate Suave 1kg", 3800.0, 15);
        System.out.println("--------------------------------------------------");
        System.out.println(producto.obtenerEstadoProducto());

        System.out.println("--------------------------------------------------");
        producto.registrarVenta(4);
        producto.registrarVenta(20);
        producto.registrarVenta(-2);

        System.out.println("--------------------------------------------------");
        producto.registrarIngresoStock(10);
        producto.registrarVenta(18);
        System.out.printf("Consulta vía getStock(): %d unidades%n", producto.getStock());

        System.out.println("--------------------------------------------------");
        System.out.println(producto.obtenerEstadoProducto());
    }
}