package lista4;

import java.util.Scanner;

public class Exercício_16 {

    public static void main(String[] args) {

    	// Exercício 16 - Transposta de matriz

        Scanner ex16 = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex16.nextInt();

            }

        }

        System.out.println("\nMatriz Transposta:");

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(matriz[j][i] + " ");

            }

            System.out.println();

        }

        ex16.close();


    }

}