package lista4;

import java.util.Scanner;

public class Exercício_12 {

    public static void main(String[] args) {

    	// Exercício 12 - Soma da matriz

        Scanner ex12 = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        int soma = 0;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex12.nextInt();

                soma += matriz[i][j];

            }

        }

        System.out.println("Soma dos elementos = " + soma);

        ex12.close();

    }

}