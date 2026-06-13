package lista4;

import java.util.Scanner;

public class Exercício_8 {

    public static void main(String[] args) {

    	// Exercício 8 - Contagem de ocorrências

        Scanner ex8 = new Scanner(System.in);

        int[] numeros = new int[10];
        int ocorrencias = 0;

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex8.nextInt();

        }

        System.out.print("Digite o valor X: ");
        int x = ex8.nextInt();

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] == x) {
                ocorrencias++;
            }

        }

        System.out.println("O valor " + x + " aparece " + ocorrencias + " vez(es).");

        ex8.close();

    }

}