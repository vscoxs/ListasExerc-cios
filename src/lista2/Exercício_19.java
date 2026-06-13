package lista2;

import java.util.Scanner;

public class Exercício_19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 19 - Classificação de temperatura
		 
		 Scanner ex19 = new Scanner(System.in);
	  
		 System.out.print("Temperatura: ");
		 double temp = ex19.nextDouble();
		 
		 if (temp > 25) {
				 System.out.println("Quente");
		 } else if (temp >= 15) {
			 System.out.println("Agradável");
		 } else {
			 System.out.println("Frio");
		 }
		 ex19.close();
		
	}
}
