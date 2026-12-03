public class Producto {
    private final String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precioInicial, int stockInicial) {
        this.codigo = (codigo == null || codigo.isBlank()) ? "PROD-000" : codigo.trim();
        this.nombre = (nombre == null || nombre.isBlank()) ? "Producto sin nombre" : nombre.trim();
        this.precio = (precioInicial >= 0.0) ? precioInicial : 0.0;
        this.stock = (stockInicial >= 0) ? stockInicial : 0;

        if (precioInicial < 0.0) {
            System.out.printf("  [%s] Precio inicial negativo (%.2f) ajustado a $0,00.%n", this.nombre, precioInicial);
        }
        if (stockInicial < 0) {
            System.out.printf("  [%s] Stock inicial negativo (%d) ajustado a 0 unidades.%n", this.nombre, stockInicial);
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0.0 || Double.isNaN(nuevoPrecio) || Double.isInfinite(nuevoPrecio)) {
            System.out.printf("  [%s] Cambio de precio rechazado: el valor (%.2f) no puede ser negativo.%n",
                    this.nombre, nuevoPrecio);
            return;
        }
        this.precio = nuevoPrecio;
        System.out.printf("  [%s] Precio actualizado a $%.2f.%n", this.nombre, this.precio);
    }

    public boolean registrarIngresoStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.printf("  [Ingreso | %s] Operación rechazada: la cantidad (%d) debe ser mayor a 0.%n",
                    this.nombre, cantidad);
            return false;
        }
        this.stock += cantidad;
        System.out.printf("  [Ingreso | %s] Ingresaron %d unidades. Stock actual: %d%n",
                this.nombre, cantidad, this.stock);
        return true;
    }

    public boolean registrarVenta(int cantidad) {
        if (cantidad <= 0) {
            System.out.printf("  [Venta | %s] Operación rechazada: la cantidad (%d) debe ser mayor a 0.%n",
                    this.nombre, cantidad);
            return false;
        }
        if (cantidad > this.stock) {
            System.out.printf("  [Venta | %s] Stock insuficiente: se solicitan %d unidades y hay %d disponibles.%n",
                    this.nombre, cantidad, this.stock);
            return false;
        }
        this.stock -= cantidad;
        double subtotal = cantidad * this.precio;
        System.out.printf("  [Venta | %s] Vendidas %d unidades por $%.2f. Stock restante: %d%n",
                this.nombre, cantidad, subtotal, this.stock);
        return true;
    }

    public String obtenerEstadoProducto() {
        return String.format("Código: %s | Producto: %s | Precio: $%.2f | Stock disponible: %d u.",
                this.codigo, this.nombre, this.precio, this.stock);
    }
}