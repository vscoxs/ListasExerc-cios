package lista2;

import java.util.Scanner;

public class Exercício_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // Exercício 7 - Média Aluno
		 
		 Scanner ex7 = new Scanner(System.in);
		  
		 System.out.print("Digite a primeira nota: ");
		 int nota1 = ex7.nextInt();
	
		 System.out.print("Digite a segunda nota: ");
		 int nota2 = ex7.nextInt();
	
		 int media = (nota1 + nota2) / 2;
		 
		 if (media >= 6) {
			  System.out.println("Aprovado");
		  }
		  else if (media >= 4) {
			  System.out.println("Recuperação");
		  } else {
			  System.out.println("Reprovado");
		  }
		 ex7.close();
		
	}
}
