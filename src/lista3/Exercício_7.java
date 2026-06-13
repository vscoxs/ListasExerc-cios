package lista3;

import java.util.Scanner;

public class Exercício_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 7 - Positivos e negativos	

		Scanner ex7 = new Scanner(System.in);

		int positivos = 0;
		int negativos = 0;

		for (int i = 1; i <= 10; i++) {

		    System.out.print("Digite um número: ");
		    int numero = ex7.nextInt();

		    if (numero > 0) {
		        positivos++;
		    } else if (numero < 0) {
		        negativos++;
		    }
		}

		System.out.println("Positivos: " + positivos);
		System.out.println("Negativos: " + negativos);

		ex7.close();
	}

}
