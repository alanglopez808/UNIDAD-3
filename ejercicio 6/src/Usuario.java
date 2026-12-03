public class Usuario {
    private static final int LONGITUD_MINIMA_PASSWORD = 8;

    private String nombreUsuario;
    private String email;
    private String password;

    public Usuario(String nombreUsuario, String email, String passwordInicial) {
        this.nombreUsuario = (nombreUsuario == null || nombreUsuario.isBlank())
                ? "usuario_invitado"
                : nombreUsuario.trim();
        this.email = (email == null || email.isBlank())
                ? "sin-correo@ejemplo.com"
                : email.trim().toLowerCase();
        this.password = (passwordInicial != null && passwordInicial.length() >= LONGITUD_MINIMA_PASSWORD)
                ? passwordInicial
                : "ClaveTemporal2026!";
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String nuevoEmail) {
        if (nuevoEmail == null || nuevoEmail.isBlank() || !nuevoEmail.contains("@") || !nuevoEmail.contains(".")) {
            System.out.printf("  [%s] Cambio de correo rechazado: formato inválido.%n", this.nombreUsuario);
            return;
        }
        this.email = nuevoEmail.trim().toLowerCase();
        System.out.printf("  [%s] Correo electrónico actualizado a: %s%n", this.nombreUsuario, this.email);
    }

    public boolean validarCredenciales(String passwordIngresada) {
        boolean coincide = passwordIngresada != null && this.password.equals(passwordIngresada);
        if (coincide) {
            System.out.printf("  [Login | %s] Credenciales válidas. Acceso concedido.%n", this.nombreUsuario);
        } else {
            System.out.printf("  [Login | %s] Credenciales inválidas. Acceso denegado.%n", this.nombreUsuario);
        }
        return coincide;
    }

    public boolean cambiarPassword(String passwordActual, String nuevaPassword) {
        if (passwordActual == null || !this.password.equals(passwordActual)) {
            System.out.printf("  [Seguridad | %s] Cambio de contraseña rechazado: la contraseña actual no coincide.%n",
                    this.nombreUsuario);
            return false;
        }
        if (nuevaPassword == null || nuevaPassword.length() < LONGITUD_MINIMA_PASSWORD) {
            System.out.printf("  [Seguridad | %s] Cambio de contraseña rechazado: la nueva clave debe tener al menos %d caracteres.%n",
                    this.nombreUsuario, LONGITUD_MINIMA_PASSWORD);
            return false;
        }
        if (this.password.equals(nuevaPassword)) {
            System.out.printf("  [Seguridad | %s] Cambio de contraseña rechazado: la nueva clave debe ser distinta a la anterior.%n",
                    this.nombreUsuario);
            return false;
        }

        this.password = nuevaPassword;
        System.out.printf("  [Seguridad | %s] Contraseña actualizada correctamente.%n", this.nombreUsuario);
        return true;
    }

    public String obtenerPerfilSeguro() {
        return String.format("Usuario: %s | Email: %s | Contraseña: [OCULTA / PROTEGIDA]",
                this.nombreUsuario, this.email);
    }
}