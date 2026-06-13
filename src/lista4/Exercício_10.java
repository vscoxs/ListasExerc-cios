package lista4;

import java.util.Scanner;

public class Exercício_10 {

    public static void main(String[] args) {

    	// Exercício 10 - Remover duplicados

        Scanner ex10 = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex10.nextInt();

        }

        System.out.println("\nValores únicos:");

        for (int i = 0; i < numeros.length; i++) {

            boolean repetido = false;

            for (int j = 0; j < i; j++) {

                if (numeros[i] == numeros[j]) {
                    repetido = true;
                    break;
                }

            }

            if (!repetido) {
                System.out.println(numeros[i]);
            }

        }

        ex10.close();

    }

}