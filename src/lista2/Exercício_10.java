package lista2;

import java.util.Scanner;

public class Exercício_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // Exercício 10 - Desconto em compra

		 Scanner ex10 = new Scanner(System.in);
		  
		 System.out.print("Valor da compra: ");
		 double valor = ex10.nextDouble();
		 
		 double desconto = valor * 0.1;
		 
		 if (valor >= 100) {
			 System.out.println("Sua compra deu: " + (valor - desconto) + "R$");
		 } else {
			 System.out.println("Sua compra deu: " + valor + "R$");
		 }
		 
		 ex10.close();
		
	}
}
