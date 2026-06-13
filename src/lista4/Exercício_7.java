package lista4;

import java.util.Scanner;

public class Exercício_7 {

    public static void main(String[] args) {

    	// Exercício 7 - Busca de elemento

        Scanner ex7 = new Scanner(System.in);

        int[] numeros = new int[10];
        boolean encontrou = false;

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex7.nextInt();

        }

        System.out.print("Digite o valor X: ");
        int x = ex7.nextInt();

        for (int i = 0; i < numeros.length; i++) {

            if (numeros[i] == x) {
                encontrou = true;
                break;
            }

        }

        if (encontrou) {
            System.out.println("O valor está presente no array.");
        } else {
            System.out.println("O valor não está presente no array.");
        }

        ex7.close();

    }

}