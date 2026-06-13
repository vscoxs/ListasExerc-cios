package lista4;

import java.util.Scanner;

public class Exercício_2 {

    public static void main(String[] args) {

        // Exercício 2 - Soma dos elementos

        Scanner ex2 = new Scanner(System.in);

        int[] numeros = new int[10];
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex2.nextInt();

            soma += numeros[i];
        }

        System.out.println("Soma dos elementos = " + soma);

        ex2.close();

    }

}