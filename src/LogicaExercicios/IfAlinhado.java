package LogicaExercicios;

import java.util.Scanner;
public class IfAlinhado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua nota: ");
        double nota =  scanner.nextDouble();

        System.out.println("Digite sua frequencia: ");
        int frequencia = scanner.nextInt();

        if (nota >= 7){
            if (frequencia >= 75) {
                System.out.println("Aprovado");
            } else {
                System.out.println("Reprovado por frequencia!");
            }
    } else {
            System.out.println("Reprovado por nota");
        }
    }
}
