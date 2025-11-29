package S12V1;

public class S12P1 {
    public static void main(String[] args) {
        Estado estado = Estado.INICIO;
        for (int paso = 0; paso < 3; paso++) {
            switch(estado){
                case INICIO -> {
                    System.out.println("Estado : INICIO -> Transicion a LOGUEADO");
                    estado = Estado.LOGUEADO;
                }

                case LOGUEADO -> {
                    System.out.println("Estado: LOGUEADO -> Transicion a SALIDA");
                            estado = Estado.SALIDA;
                }
                case SALIDA -> {
                    System.out.println("Estado: SALIDA → Sesión finalizada");
                }
            }

        }
    }
}
