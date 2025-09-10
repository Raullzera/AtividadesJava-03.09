package LogicaExercicios;

import java.util.Scanner;
public class DoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        do {
            System.out.println("Digite um número (-1 para sair): ");
            numero = scanner.nextInt();
        } while (numero != -1);
        scanner.close();
    }
}
