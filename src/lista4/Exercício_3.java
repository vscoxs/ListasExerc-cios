package lista4;

import java.util.Scanner;

public class Exercício_3 {

    public static void main(String[] args) {
    	
    	// Exercício 3 - Maior e menor valor

    	Scanner ex3 = new Scanner(System.in);

        int[] numeros = new int[8];

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex3.nextInt();

        }

        int maior = numeros[0];
        int menor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {

            if (numeros[i] > maior) {
                maior = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }

        }

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);

        ex3.close();
    }

}