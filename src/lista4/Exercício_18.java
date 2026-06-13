package lista4;

import java.util.Scanner;

public class Exercício_18 {

    public static void main(String[] args) {

    	// Exercício 18 - Soma de duas matrizes

        Scanner ex18 = new Scanner(System.in);

        int[][] matriz1 = new int[3][3];
        int[][] matriz2 = new int[3][3];
        int[][] matriz3 = new int[3][3];

        System.out.println("Digite os valores da primeira matriz:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("[" + i + "][" + j + "]: ");
                matriz1[i][j] = ex18.nextInt();

            }

        }

        System.out.println("\nDigite os valores da segunda matriz:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("[" + i + "][" + j + "]: ");
                matriz2[i][j] = ex18.nextInt();

            }

        }

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];

            }

        }

        System.out.println("\nMatriz Soma:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(matriz3[i][j] + " ");

            }

            System.out.println();

        }

        ex18.close();

    }

}