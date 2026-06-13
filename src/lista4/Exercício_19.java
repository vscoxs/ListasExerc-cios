package lista4;

import java.util.Scanner;

public class Exercício_19 {

    public static void main(String[] args) {

    	// Exercício 19 - Matriz identidade

        Scanner ex19 = new Scanner(System.in);

        int[][] matriz = new int[3][3];
        boolean identidade = true;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = ex19.nextInt();

            }

        }

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (i == j) {

                    if (matriz[i][j] != 1) {
                        identidade = false;
                    }

                } else {

                    if (matriz[i][j] != 0) {
                        identidade = false;
                    }

                }

            }

        }

        if (identidade) {
            System.out.println("A matriz é identidade.");
        } else {
            System.out.println("A matriz não é identidade.");
        }

        ex19.close();

    }

}