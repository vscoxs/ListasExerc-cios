package lista4;

import java.util.Scanner;

public class Exercício_15 {

    public static void main(String[] args) {

    	// Exercício 15 - Contagem de pares

        Scanner ex15 = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int pares = 0;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex15.nextInt();

                if (matriz[i][j] % 2 == 0) {

                    pares++;

                }

            }

        }

        System.out.println("Quantidade de números pares = " + pares);

        ex15.close();

    }

}