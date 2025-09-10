package LogicaExercicios;

public class ForAninhado {
    public static void main(String[] args) {
        int[][] matriz = new int[5][5];
        for (int i = 0; i < 5; i++){
            for (int j = 0; j < 5; j++){
                matriz[i][j] = i + j;
                System.out.println(matriz[i][j] + "");
            }

            System.out.println();
        }
    }
}
