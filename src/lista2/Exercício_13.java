package lista2;

import java.util.Scanner;

public class Exercício_13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


//		 Exercício 13 - Ano bissexto

		 Scanner ex13 = new Scanner(System.in);
		 
		 System.out.print("Ano: ");
		 int ano = ex13.nextInt();
		 
		 if (ano % 4 == 0 && ano % 100 != 0) {
			 System.out.println("O ano de " + ano + " é bissexto");
		 } else if (ano % 400 == 0) {
			 System.out.println("O ano de " + ano + " é bissexto");
		 } else {
			 System.out.println("O ano de " + ano + " NÃO É bissexto");
		 }
		 
		 ex13.close();
		
	}
}
