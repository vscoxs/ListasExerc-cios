package lista3;

import java.util.Scanner;

public class Exercício_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Exercício 12 - Menu interativo

		Scanner ex12 = new Scanner(System.in);

		int opcao;

		do {

		    System.out.println("\n1 - Somar");
		    System.out.println("2 - Subtrair");
		    System.out.println("3 - Sair");

		    System.out.print("Escolha: ");
		    opcao = ex12.nextInt();

		    if (opcao == 1) {

		        System.out.print("Primeiro número: ");
		        int a = ex12.nextInt();

		        System.out.print("Segundo número: ");
		        int b = ex12.nextInt();

		        System.out.println("Resultado: " + (a + b));

		    } else if (opcao == 2) {

		        System.out.print("Primeiro número: ");
		        int a = ex12.nextInt();

		        System.out.print("Segundo número: ");
		        int b = ex12.nextInt();

		        System.out.println("Resultado: " + (a - b));

		    }

		} while (opcao != 3);

		System.out.println("Programa encerrado.");

		ex12.close();
		 
		}
	}

