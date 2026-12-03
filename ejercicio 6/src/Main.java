public class Main {
    public static void main(String[] args) {
        System.out.println("=== Validación de Credenciales de Usuario ===");

        Usuario usuario = new Usuario("lalan_dev", "lalan.dev@ejemplo.com", "Mendoza2026#");
        System.out.println("--------------------------------------------------");
        System.out.println(usuario.obtenerPerfilSeguro());

        System.out.println("--------------------------------------------------");
        usuario.validarCredenciales("claveIncorrecta");
        usuario.validarCredenciales("Mendoza2026#");

        System.out.println("--------------------------------------------------");
        usuario.cambiarPassword("malClave", "NuevaClave2026!");
        usuario.cambiarPassword("Mendoza2026#", "123");
        usuario.cambiarPassword("Mendoza2026#", "Mendoza2026#");
        usuario.cambiarPassword("Mendoza2026#", "RulosYCodigo#99");

        System.out.println("--------------------------------------------------");
        usuario.validarCredenciales("Mendoza2026#");
        usuario.validarCredenciales("RulosYCodigo#99");
        System.out.println(usuario.obtenerPerfilSeguro());
    }
}