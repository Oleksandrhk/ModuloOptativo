package S12V2;

public class EstadoLogueado implements EstadoSesion{
    public EstadoSesion siguiente() {
        return new EstadoSalida();
    }
    public void mostrar() {
        System.out.println("Estado: LOGUEADO → Transición a SALIDA");
    }
}
