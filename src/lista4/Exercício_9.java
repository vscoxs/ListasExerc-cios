package lista4;

import java.util.Scanner;

public class Exercício_9 {

    public static void main(String[] args) {

    	// Exercício 9 - Ordenação (básica)

        Scanner ex9 = new Scanner(System.in);

        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex9.nextInt();

        }

        for (int i = 0; i < numeros.length - 1; i++) {

            for (int j = i + 1; j < numeros.length; j++) {

                if (numeros[i] > numeros[j]) {

                    int aux = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = aux;

                }

            }

        }

        System.out.println("\nArray em ordem crescente:");

        for (int i = 0; i < numeros.length; i++) {

            System.out.println(numeros[i]);

        }

        ex9.close();

    }

}