package lista4;

import java.util.Scanner;

public class Exercício_17 {

    public static void main(String[] args) {

    	// Exercício 17 - Multiplicação por escalar

        Scanner ex17 = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex17.nextInt();

            }

        }

        System.out.print("Digite o número multiplicador: ");
        int numero = ex17.nextInt();

        System.out.println("\nMatriz resultante:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print((matriz[i][j] * numero) + " ");

            }

            System.out.println();

        }

        ex17.close();

    }

}