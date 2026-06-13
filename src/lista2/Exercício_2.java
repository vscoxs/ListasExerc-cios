package lista2;

import java.util.Scanner;

public class Exercício_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Exercício 2 - Par ou ímpar
		  
		  Scanner ex2 = new Scanner(System.in);
		  
		  System.out.print("Número: ");
		  
		  int numeroex2 = ex2.nextInt();
		  
		  if (numeroex2 % 2 == 0) {
		   System.out.println("O número " + numeroex2 + " é par" );
		  }
		  else {
		   System.out.println("O número " + numeroex2 + " é ímpar" );
		  }
			ex2.close();
			
		
	}

}
