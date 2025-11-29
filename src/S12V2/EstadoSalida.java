package S12V2;

public class EstadoSalida implements EstadoSesion{
    public EstadoSesion siguiente() {
        return this;  // No hay más transición real
    }
    public void mostrar() {
        System.out.println("Estado: SALIDA → Sesión finalizada");
    }
}
