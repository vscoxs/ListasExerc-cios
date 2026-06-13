package lista3;

import java.util.Scanner;

public class Exercício_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 8 - Média de valores

		Scanner ex8 = new Scanner(System.in);

		System.out.print("Quantos números deseja informar? ");
		int quantidade = ex8.nextInt();

		double soma = 0;

		for (int i = 1; i <= quantidade; i++) {

		    System.out.print("Número " + i + ": ");
		    soma += ex8.nextDouble();
		}

		double media = soma / quantidade;

		System.out.println("Média: " + media);

		ex8.close();
	
	}

}
