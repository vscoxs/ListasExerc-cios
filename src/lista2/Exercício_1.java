package lista2;

import java.util.Scanner;

public class Exercício_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Exercício 1 - Número positivo, negativo ou zero
		  
		  Scanner ex1 = new Scanner(System.in);
		  
		  System.out.print("Número: ");
		  
		  int numeroex1 = ex1.nextInt();
		  
		  if (numeroex1 > 0) {
		   System.out.println("Positivo");
		  } else if (numeroex1 < 0) {
		   System.out.println("Negativo");
		  } else {
		   System.out.println("Zero");
		  }
			ex1.close();
		
	}

}
