package lista2;

import java.util.Scanner;

public class Exercício_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // Exercício 6 - Classificação por idade
		  
	  Scanner ex6 = new Scanner(System.in);
	  
	  System.out.print("Idade: ");
	  
	  int idade6 = ex6.nextInt();
	  
	  if (idade6 >= 0 && idade6 <= 12) {
	   System.out.println("Criança");
	  } else if (idade6 >= 13 && idade6 <= 17) {
	   System.out.println("Adolescente");
	  } else if (idade6 >= 18 && idade6 <= 59) {
	   System.out.println("Adulto");
	  } else {
	   System.out.println("Idoso");
	  }
		ex6.close();
		
	}
}
