package LogicaExercicios;

public class ForEach {
    public static void main(String[] args) {
        double[] notas = {6.0, 9.5, 7.0, 4.5};
        double soma = 0;

        for (double n : notas) {
            soma += n;
        }

        double media = soma / notas.length;
        System.out.println("Média das notas: " + media);
    }
}
