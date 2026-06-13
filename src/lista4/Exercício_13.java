package lista4;

import java.util.Scanner;

public class Exercício_13 {

    public static void main(String[] args) {

    	// Exercício 13 - Soma da diagonal principal

        Scanner ex13 = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int soma = 0;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex13.nextInt();

            }

        }

        for (int i = 0; i < 3; i++) {

            soma += matriz[i][i];

        }

        System.out.println("Soma da diagonal principal = " + soma);

        ex13.close();

    }

}