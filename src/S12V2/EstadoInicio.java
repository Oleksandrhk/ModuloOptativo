package S12V2;

public class EstadoInicio implements EstadoSesion {
    public EstadoSesion siguiente() {
        return new EstadoLogueado();
    }
    public void mostrar (){
        System.out.println("Estado: INICIO → Transición a LOGUEADO");
    }
}

