package lista5;

import java.util.Scanner;


//Exercício 4 - Dividindo um sistema de notas	


public class Exercício_4 {

    public static double lerNota(Scanner ex4, int numeroNota) {

        System.out.print("Digite a nota " + numeroNota + ": ");
        return ex4.nextDouble();

    }

    public static double calcularMedia(double n1, double n2, double n3) {

        return (n1 + n2 + n3) / 3;

    }

    public static String verificarSituacao(double media) {

        if (media >= 6) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }

    }

    public static void mostrarResultado(double media, String situacao) {

        System.out.println("Média: " + media);
        System.out.println("Situação: " + situacao);

    }

    public static void main(String[] args) {

        Scanner ex4 = new Scanner(System.in);

        double nota1 = lerNota(ex4, 1);
        double nota2 = lerNota(ex4, 2);
        double nota3 = lerNota(ex4, 3);

        double media = calcularMedia(nota1, nota2, nota3);

        String situacao = verificarSituacao(media);

        mostrarResultado(media, situacao);

        ex4.close();

    }

}