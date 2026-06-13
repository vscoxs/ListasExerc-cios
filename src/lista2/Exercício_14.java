package lista2;

import java.util.Scanner;

public class Exercício_14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 14 - Tipo de triângulo
		 
		 Scanner ex14 = new Scanner(System.in);
		 
		 System.out.print("Lado 1: ");
		 double lado1 = ex14.nextDouble();
		 
		 System.out.print("Lado 2: ");
		 double lado2 = ex14.nextDouble();
		 
		 System.out.print("Lado 3: ");
		 double lado3 = ex14.nextDouble();
		 
		 if (lado1 != 0.0 && lado2 != 0.0 && lado3 != 0.0) {
			 if (lado1 == lado2 && lado1 == lado3) {
				 System.out.println("Triângulo Equilátero");
				 } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
					 System.out.println("Triângulo Isósceles");
				 } else {
				 System.out.println("Triângulo Escaleno");
				 }
		 } else {
			 System.out.println("Isso não é uma forma");
		 }
		 
		 ex14.close(); 
		
	}
}
