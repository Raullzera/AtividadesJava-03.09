package LogicaExercicios;

import java.util.Scanner;

public class WhileAlinhado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;

        System.out.print("Informe o número para a tabuada: ");
        numero = scanner.nextInt();

        System.out.println("Tabuada do " + numero + ":");


        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }
    }
}