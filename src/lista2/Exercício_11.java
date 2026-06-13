package lista2;

import java.util.Scanner;

public class Exercício_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 11 - Calculadora com switch
		 
	   Scanner ex11 = new Scanner(System.in);
	
	   System.out.print("Digite o primeiro número: ");
	   double num1 = ex11.nextDouble();
	     
	   System.out.print("Selecione a operação (+, -, *, /): ");
	   String operacao = ex11.next();
	     
	   System.out.print("Digite o segundo número: ");
	   double num2 = ex11.nextDouble();
	
	   switch (operacao) {
	
	   case "+":
	       System.out.println("Resultado: " + (num1 + num2));
	       break;
	
	   case "-":
	       System.out.println("Resultado: " + (num1 - num2));
	       break;
	
	   case "*":
	       System.out.println("Resultado: " + (num1 * num2));
	       break;
	
	   case "/":
	    if (num2 != 0) {
	       System.out.println("Resultado: " + (num1 / num2));
	    } else {
	    	 System.out.println("Divisão por zero não é possível");
	    	}
	    break;
	
	    }
	
	    ex11.close();
		
	}
}
