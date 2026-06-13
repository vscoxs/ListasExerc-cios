package lista2;

import java.util.Scanner;

public class Exercício_15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 15 - IMC (Índice de Massa Corporal)

		 Scanner ex15 = new Scanner(System.in);
		 
		 System.out.print("Peso: ");
		 double peso = ex15.nextDouble();
		 
		 System.out.print("Altura: ");
		 double altura = ex15.nextDouble();
		 
		 double imc = peso / (altura*altura);
		 
		 if (imc < 18.5) {
			 System.out.println("Abaixo do peso");
		 } else if (imc < 24.9) {
			 System.out.println("Normal");
		 } else if (imc < 29.9) {
			 System.out.println("Sobrepeso");
		 } else {
			 System.out.println("Obesidade");
		 }
		
		 ex15.close();
		
	}
}
