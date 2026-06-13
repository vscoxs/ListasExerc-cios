package lista2;

import java.util.Scanner;

public class Exercício_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // Exercício 8 - Maior de três números
		  
		 Scanner ex8 = new Scanner(System.in);
	  
		 System.out.print("Digite o primeiro número: ");
		 int num1 = ex8.nextInt();
	
		 System.out.print("Digite o segundo número: ");
		 int num2 = ex8.nextInt();
		 
		 System.out.print("Digite o terceiro número: ");
		 int num3 = ex8.nextInt();
		 
		 if (num1 > num2) {
			 if (num1 > num3) {
				 System.out.println(num1);
			 }
			 else {
				 System.out.println(num3);
			 }
		 } else if (num2 > num3) {
			 System.out.println(num2);
		 } else {
			 System.out.println(num3);
		 }
		 ex8.close();
		 
		
	}
}
