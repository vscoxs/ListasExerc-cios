package lista2;

import java.util.Scanner;

public class Exercício_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		  // Exercício 3 - Maior de idade
		  
	  Scanner ex3 = new Scanner(System.in);
	  
	  System.out.print("Idade: ");
	  
	  int idade = ex3.nextInt();
	  
	  if (idade >= 18) {
	   System.out.println("Maior de idade");
	  }
	  else {
	   System.out.println("Menor de idade");
	  }
		ex3.close();
		
	}

}