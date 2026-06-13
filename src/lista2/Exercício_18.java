package lista2;

import java.util.Scanner;

public class Exercício_18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		 Exercício 18 - Menu interativo
		 
		 Scanner ex18 = new Scanner(System.in);
		 
		 while (true) {
			 
		 System.out.println("1 - Somar");
		 System.out.println("2 - Subtrair");
		 System.out.println("3 - Sair");
	 
		 System.out.print("Selecione uma opção: ");
		 int opcao = ex18.nextInt();
	     
		 switch (opcao) {
		 
		 case 1:
			 
			 System.out.print("Digite o primeiro número: ");
			 double num1 = ex18.nextDouble(); 
			 
			 System.out.print("Digite o segundo número: ");
		     double num2 = ex18.nextDouble();
		     
		     System.out.println("Soma = " + (num1 + num2));
		     break;
		     
		 case 2:
			 
			 System.out.print("Digite o primeiro número: ");
			 num1 = ex18.nextDouble(); 
			 
			 System.out.print("Digite o segundo número: ");
		     num2 = ex18.nextDouble();
		     
		     System.out.println("Subtração = " + (num1 - num2));
		     break;
		     
		 case 3:
			 System.out.println("Você saiu");
			 ex18.close();
			 return;
		 
		 default:
	         System.out.println("Opção inválida");
		 }
		 
		}
		
	}
}
