package LogicaExercicios;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1 ou 2. Escolha uma categoria: ");
        int categoria =  scanner.nextInt();
        System.out.println("1 ou 2. Escolha uma opção: ");
        int opcao = scanner.nextInt();

        switch (categoria){
            case 1 -> {
                System.out.println("Categoria: Geografia");
                switch (opcao){
                    case 1 -> System.out.println("Brasil");
                    case 2 -> System.out.println("Guatemala");
                }
            }

            case 2 -> {
                System.out.println("Categoria: Corinthians");
                switch (opcao){
                    case 1 -> System.out.println("Chupa porco");
                    case 2 -> System.out.println("Vai Corinthians");
                }
            }
        }
    }
}
