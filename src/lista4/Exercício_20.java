package lista4;

import java.util.Scanner;

public class Exercício_20 {

    public static void main(String[] args) {

    	// Exercício 20 - Soma por linha e coluna

        Scanner ex20 = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex20.nextInt();

            }

        }

        System.out.println("\nSoma das linhas:");

        for (int i = 0; i < 3; i++) {

            int somaLinha = 0;

            for (int j = 0; j < 3; j++) {

                somaLinha += matriz[i][j];

            }

            System.out.println("Linha " + (i + 1) + ": " + somaLinha);

        }

        System.out.println("\nSoma das colunas:");

        for (int j = 0; j < 3; j++) {

            int somaColuna = 0;

            for (int i = 0; i < 3; i++) {

                somaColuna += matriz[i][j];

            }

            System.out.println("Coluna " + (j + 1) + ": " + somaColuna);

        }

        ex20.close();

    }

}