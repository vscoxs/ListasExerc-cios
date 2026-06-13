package lista2;

import java.util.Scanner;

public class Exercício_9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  // Exercício 9 - Login simples
		 
		 Scanner ex9 = new Scanner(System.in);
		  
		 System.out.print("Login: ");
		 String log = ex9.nextLine();
	
		 System.out.print("Senha: ");
		 String senha = ex9.nextLine();
		 
		 if (log.equals("admin") && senha.equals("1234")) {
		 System.out.println("Permitido");
		 } else {
		 System.out.println("Negado");
		 }
		 ex9.close();
		
	}
}
