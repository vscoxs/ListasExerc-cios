package lista2;

import java.util.Scanner;

public class Exercício_20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 20 - Sistema de imposto
		 
		 Scanner ex20 = new Scanner(System.in);
	  
		 System.out.print("Salário: ");
		 double salario = ex20.nextDouble();
		 
		 if (salario <= 2000) {
				 System.out.println("Isento");
		 } else if (salario <= 5000) {
			 System.out.println("Você deve pagar " + (salario * 0.1) + " de imposto");
		 } else {
			 System.out.println("Você deve pagar " + (salario * 0.2) + " de imposto");
		 }
		 
		 ex20.close();
		
	}
}
