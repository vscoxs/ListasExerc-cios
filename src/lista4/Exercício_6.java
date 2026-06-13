package lista4;

import java.util.Scanner;

public class Exercício_6 {

    public static void main(String[] args) {

    	// Exercício 6 - Inverter array

        Scanner ex6 = new Scanner(System.in);

        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex6.nextInt();

        }

        System.out.println("\nArray na ordem inversa:");

        for (int i = numeros.length - 1; i >= 0; i--) {

            System.out.println(numeros[i]);

        }

        ex6.close();

    }

}