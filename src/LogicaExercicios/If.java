package LogicaExercicios;

import java.util.Scanner;

public class If {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um valor: ");
        int valor = scanner.nextInt();

        if (valor >= 0){
            System.out.println("Seu valor é positivo!");
        } else {
            System.out.println("Seu valor é negativo!");
        }
    }
}