package lista3;

import java.util.Scanner;

public class Exercício_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 6 - Maior número	

		Scanner ex6 = new Scanner(System.in);

		int maior = Integer.MIN_VALUE;

		for (int i = 1; i <= 5; i++) {
		    System.out.print("Digite um número: ");
		    int numero = ex6.nextInt();

		    if (numero > maior) {
		        maior = numero;
		    }
		}

		System.out.println("Maior número: " + maior);

		ex6.close();
		
        }
	}

