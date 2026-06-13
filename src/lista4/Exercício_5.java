package lista4;

import java.util.Scanner;

public class Exercício_5 {

    public static void main(String[] args) {

    	// Exercício 5 - Contagem de pares

        Scanner ex5 = new Scanner(System.in);

        int[] numeros = new int[10];
        int pares = 0;

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex5.nextInt();

            if (numeros[i] % 2 == 0) {
                pares++;
            }

        }

        System.out.println("Quantidade de números pares: " + pares);

        ex5.close();

    }

}