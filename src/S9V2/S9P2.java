package S9V2;

public class S9P2 {
    public static void main(String[] args) {
        int entradaUsuario = 5;
        OpcionMenu opcion = convertir(entradaUsuario);

        switch(opcion){
            case OPCION_1 -> System.out.println("Opcion 1!");
            case OPCION_2 -> System.out.println("Opcion 2!");
            case OPCION_3 -> System.out.println("Opcion 3!");
            case OPCION_4 -> System.out.println("Opcion 4!");
            case OPCION_5 -> System.out.println("opcion 5!");
        }
    }
    static OpcionMenu convertir(int numero){
        return switch(numero){
           case 1 -> OpcionMenu.OPCION_1;
           case 2 -> OpcionMenu.OPCION_2;
           case 3 -> OpcionMenu.OPCION_3;
           case 4 -> OpcionMenu.OPCION_4;
           case 5 -> OpcionMenu.OPCION_5;
            default -> throw new IllegalArgumentException("Opcion inválida");
        };
    }
}
