package S10V2;

public class S10P2 {
    public static void main(String[] args) {
        int[][] matriz = {
                {3, 4, 7},
                {8, 1, 9},
                {4, 6, 2}
        };

        int objetivo = 4;
        buscar:
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if(matriz[i][j] == objetivo){
                    System.out.println("Encontrado en [" + i + "][" + j + "]");
                    break buscar;   // rompe ambos bucles de una vez
                }
            }
        }
    }
}
