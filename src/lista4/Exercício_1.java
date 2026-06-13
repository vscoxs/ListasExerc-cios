package lista4;

import java.util.Scanner;

public class Exercício_1 {

    public static void main(String[] args) {

        // Exercício 1 - Leitura e exibição

        Scanner ex1 = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex1.nextInt();

        }

        System.out.println("\nValores digitados:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.println(numeros[i]);

        }

        ex1.close();

    }

}