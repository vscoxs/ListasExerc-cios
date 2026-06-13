package lista2;

import java.util.Scanner;

public class Exercício_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 12 - Dia da semana
		 
		 Scanner ex12 = new Scanner(System.in);
		 
		 System.out.print("Dia da Semana: ");
		 int dia = ex12.nextInt();
		 
	     switch (dia) {
	
	     case 1:
	         System.out.println("Domingo");
	         break;
	
	     case 2:
	         System.out.println("Segunda");
	         break;
	
	     case 3:
	         System.out.println("Terça");
	         break;
	
	     case 4:
	         System.out.println("Quarta");
	         break;
	
	     case 5:
	         System.out.println("Quinta");
	         break;
	
	     case 6:
	         System.out.println("Sexta");
	         break;
	
	     case 7:
	         System.out.println("Sábado");
	         break;
	
	     default:
	         System.out.println("Dia inválido");
	     }
	
	     ex12.close();
	}
}
