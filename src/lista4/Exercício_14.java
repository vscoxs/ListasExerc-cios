package lista4;

import java.util.Scanner;

public class Exercício_14 {

    public static void main(String[] args) {

    	// Exercício 14 - Maior valor da matriz

        Scanner ex14 = new Scanner(System.in);

        int[][] matriz = new int[4][4];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex14.nextInt();

            }

        }

        int maior = matriz[0][0];

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                if (matriz[i][j] > maior) {

                    maior = matriz[i][j];

                }

            }

        }

        System.out.println("Maior valor da matriz = " + maior);

        ex14.close();

    }

}