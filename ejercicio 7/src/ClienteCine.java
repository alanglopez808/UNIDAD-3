public class ClienteCine {
    private static final int EDAD_MAYORES = 18;
    private static final int EDAD_MAXIMA_RAZONABLE = 120;

    private String nombre;
    private int edad;
    private boolean tieneMembresiaVip;

    public ClienteCine(String nombre, int edadInicial, boolean tieneMembresiaVip) {
        this.nombre = (nombre == null || nombre.isBlank()) ? "Cliente sin nombre" : nombre.trim();
        this.edad = validarEdadInicial(edadInicial);
        this.tieneMembresiaVip = tieneMembresiaVip;
    }

    private int validarEdadInicial(int edadInicial) {
        if (edadInicial < 0 || edadInicial > EDAD_MAXIMA_RAZONABLE) {
            System.out.printf("  [%s] Edad inicial inválida (%d) ajustada a 0.%n", this.nombre, edadInicial);
            return 0;
        }
        return edadInicial;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public boolean isTieneMembresiaVip() {
        return tieneMembresiaVip;
    }

    public boolean setEdad(int nuevaEdad) {
        if (nuevaEdad < 0 || nuevaEdad > EDAD_MAXIMA_RAZONABLE) {
            System.out.printf("  [Control Edad | %s] Valor %d rechazado: debe estar entre 0 y %d años.%n",
                    this.nombre, nuevaEdad, EDAD_MAXIMA_RAZONABLE);
            return false;
        }
        if (nuevaEdad < this.edad) {
            System.out.printf("  [Control Edad | %s] Retroceso de edad (%d -> %d) rechazado sin validación oficial.%n",
                    this.nombre, this.edad, nuevaEdad);
            return false;
        }
        this.edad = nuevaEdad;
        System.out.printf("  [Control Edad | %s] Edad actualizada a %d años.%n", this.nombre, this.edad);
        return true;
    }

    public void setTieneMembresiaVip(boolean tieneMembresiaVip) {
        this.tieneMembresiaVip = tieneMembresiaVip;
        System.out.printf("  [Membresía VIP | %s] Estado actualizado a: %s%n",
                this.nombre, this.tieneMembresiaVip ? "ACTIVA" : "NO ACTIVA");
    }

    public boolean esAptoParaFuncionMayores() {
        return this.edad >= EDAD_MAYORES;
    }

    public boolean puedeIngresarSalaVip() {
        return this.tieneMembresiaVip && esAptoParaFuncionMayores();
    }

    public void mostrarDiagnosticoAcceso() {
        System.out.printf("Cliente: %s | Edad: %d | Membresía VIP: %s%n",
                this.nombre, this.edad, this.tieneMembresiaVip ? "Sí" : "No");
        System.out.printf("  - Apto función mayores (+%d): %s%n",
                EDAD_MAYORES, esAptoParaFuncionMayores() ? "PERMITIDO" : "DENEGADO");
        System.out.printf("  - Acceso Sala VIP (+%d y VIP): %s%n",
                EDAD_MAYORES, puedeIngresarSalaVip() ? "PERMITIDO" : "DENEGADO");
    }
}