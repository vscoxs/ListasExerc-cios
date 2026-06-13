package lista3;

import java.util.Scanner;

public class Exercício_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 11 - Validação de número
		
		Scanner ex11 = new Scanner(System.in);

		int numero;

		do {

		    System.out.print("Digite um número entre 1 e 10: ");
		    numero = ex11.nextInt();

		} while (numero < 1 || numero > 10);

		System.out.println("Número válido!");

		ex11.close();
	}

}
