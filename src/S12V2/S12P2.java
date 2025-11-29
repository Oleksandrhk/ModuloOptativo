package S12V2;

public class S12P2 {
    public static void main(String[] args) {
        EstadoSesion estado = new EstadoInicio();
        for (int i = 0; i < 3; i++) {
            estado.mostrar();
            estado = estado.siguiente();
        }
    }
}
