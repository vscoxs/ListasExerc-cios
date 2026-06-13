package lista2;

import java.util.Scanner;

public class Exercício_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	  // Exercício 4 - Maior número
	  
	 Scanner ex4 = new Scanner(System.in);
  
	 System.out.print("Digite o primeiro número: ");
	     int num1 = ex4.nextInt();
	 
	     System.out.print("Digite o segundo número: ");
	 int num2 = ex4.nextInt();
	
	 
	  if (num1 > num2) {
	   System.out.println(num1 + " > " + num2);
	  }
	  else if (num2 > num1) {
	   System.out.println(num2 + " > " + num1);
	  } else {
	   System.out.println("Os números são iguais");
	  }
	
	  ex4.close();
		
	}
}
