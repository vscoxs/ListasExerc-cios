package lista3;

import java.util.Scanner;

public class Exercício_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 10 - Soma até digitar zero

		Scanner ex10 = new Scanner(System.in);

		int soma = 0;
		int numero;

		do {

		    System.out.print("Digite um número (0 para sair): ");
		    numero = ex10.nextInt();

		    soma += numero;

		} while (numero != 0);

		System.out.println("Soma total: " + soma);

		ex10.close();
		
        }
	}

