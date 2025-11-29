package S10V1;

public class S10P1 {
    public static void main(String[] args) {
        int [][] matriz={
                {3, 5, 7},
                {8, 3, 9},
                {1, 6, 3}
        };

        int objetico = 1;
        boolean encontrado = false;

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == objetico){
                    System.out.println("Se ha encontrado en [ " + i + " ][ " + j + " ] ");
                    encontrado = true;
                    break;
                }

            }
            if(encontrado) break;
        }
    }
}
