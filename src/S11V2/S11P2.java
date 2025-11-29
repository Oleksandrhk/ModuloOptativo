package S11V2;

public class S11P2 {
    public static void main(String[] args) {
        int opcion = 3;
        procesarOpcion( opcion );
    }

    static void procesarOpcion(int opcion){
        if(opcion == 1) registrarUsuario();
        else if(opcion == 2) iniciarSesion();
        else if ( opcion == 3) mostrarPerfil();
        else if( opcion == 4) cerrarSesion();
        else System.out.println("Opcion inválida");
    }

    static void registrarUsuario() {
        System.out.println("Registrando usuario...");
    }

    static void iniciarSesion() {
        System.out.println("Iniciando sesión...");
    }

    static void mostrarPerfil() {
        System.out.println("Mostrando perfil...");
    }

    static void cerrarSesion() {
        System.out.println("Cerrando sesión...");
    }
}
