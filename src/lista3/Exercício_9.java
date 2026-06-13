package lista3;

import java.util.Scanner;

public class Exercício_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 9 - Fatorial	

		Scanner ex9 = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int numero = ex9.nextInt();

		int fatorial = 1;

		for (int i = 1; i <= numero; i++) {
		    fatorial *= i;
		}

		System.out.println("Fatorial = " + fatorial);

		ex9.close();
	}

}
