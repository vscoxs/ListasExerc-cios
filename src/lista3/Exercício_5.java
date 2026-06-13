package lista3;

import java.util.Scanner;

public class Exercício_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Exercício 5 - Tabuada	
		
		
		Scanner ex5 = new Scanner(System.in);

		System.out.print("Digite um número: ");
		int numero = ex5.nextInt();

		for (int i = 1; i <= 10; i++) {
		    System.out.println(numero + " x " + i + " = " + (numero * i));
		}

		ex5.close();
	}

}
