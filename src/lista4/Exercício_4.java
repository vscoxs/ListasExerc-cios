package lista4;

import java.util.Scanner;

public class Exercício_4 {

    public static void main(String[] args) {

    	 // Exercício 4 - Média

        Scanner ex4 = new Scanner(System.in);

        double[] numeros = new double[6];
        double soma = 0;

        for (int i = 0; i < numeros.length; i++) {

            System.out.print("Digite o número " + (i + 1) + ": ");
            numeros[i] = ex4.nextDouble();

            soma += numeros[i];

        }

        double media = soma / numeros.length;

        System.out.println("Média = " + media);

        ex4.close();

    }

}