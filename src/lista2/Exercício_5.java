package lista2;

import java.util.Scanner;

public class Exercício_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // Exercício 5 - Número dentro de intervalo

	  Scanner ex5 = new Scanner(System.in);
	  
	  System.out.print("Número: ");
	  
	  int numeroex5 = ex5.nextInt();
	  
	  if (numeroex5 >= 10 && numeroex5 <= 50) {
	   System.out.println("Dentro do intervalo");
	  }
	  else {
	   System.out.println("Fora do intervalo");
	  }
		ex5.close();
		
	}
}
